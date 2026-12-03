package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.mapper.LibroMapper;
import es.azarquiel.dwes.modelo.Libro;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LibroDAOImpl implements LibroDAO {
    private static final String SELECT = """
            SELECT l.id, l.titulo, l.isbn, l.anio, l.precio, l.sinopsis, l.imagen,
                   l.autor_id, l.categoria_id, a.nombre autor_nombre, c.nombre categoria_nombre
            FROM libro l JOIN autor a ON a.id = l.autor_id
                         JOIN categoria c ON c.id = l.categoria_id
            """;
    private static final String ORDEN = " ORDER BY l.titulo, l.id";
    private final LibroMapper mapper = new LibroMapper();
    private final DataSource dataSource;

    public LibroDAOImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Libro> findAll() {
        return consultar(SELECT + ORDEN, null);
    }

    @Override
    public Libro findById(long id) {
        List<Libro> libros = consultar(SELECT + " WHERE l.id = ?", id);
        return libros.isEmpty() ? null : libros.get(0);
    }

    @Override
    public List<Libro> buscar(String texto) {
        return consultar(SELECT + " WHERE LOWER(l.titulo) LIKE ?" + ORDEN,
                "%" + texto.toLowerCase(Locale.ROOT) + "%");
    }

    @Override
    public Long insert(Libro libro) {
        return escribir(con -> {
            String sql = """
                    INSERT INTO libro (titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id)
                    VALUES (?,?,?,?,?,?,?,?)
                    """;
            try (PreparedStatement ps = con.prepareStatement(sql, new String[]{"ID"})) {
                asignar(ps, libro);
                ps.executeUpdate();
                try (ResultSet claves = ps.getGeneratedKeys()) {
                    if (!claves.next()) {
                        throw new SQLException("No se recuperó la clave ID");
                    }
                    return claves.getLong(1);
                }
            }
        });
    }

    @Override
    public boolean update(Libro libro) {
        return escribir(con -> {
            String sql = """
                    UPDATE libro SET titulo=?,isbn=?,anio=?,precio=?,sinopsis=?,imagen=?,
                                     autor_id=?,categoria_id=? WHERE id=?
                    """;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                asignar(ps, libro);
                ps.setLong(9, libro.getId());
                return ps.executeUpdate() == 1;
            }
        });
    }

    @Override
    public boolean delete(long id) {
        return escribir(con -> {
            try (PreparedStatement ps = con.prepareStatement("DELETE FROM libro WHERE id=?")) {
                ps.setLong(1, id);
                return ps.executeUpdate() == 1;
            }
        });
    }

    private List<Libro> consultar(String sql, Object parametro) {
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (parametro != null) {
                ps.setObject(1, parametro);
            }
            List<Libro> libros = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapper.convertir(rs));
                }
            }
            return libros;
        } catch (SQLException error) {
            throw new IllegalStateException("Error al consultar Biblioteca", error);
        }
    }

    private void asignar(PreparedStatement ps, Libro libro) throws SQLException {
        ps.setString(1, libro.getTitulo());
        ps.setString(2, libro.getIsbn());
        ps.setInt(3, libro.getAnio());
        ps.setBigDecimal(4, libro.getPrecio());
        ps.setString(5, libro.getSinopsis());
        ps.setString(6, libro.getImagen());
        ps.setLong(7, libro.getAutor().getId());
        ps.setLong(8, libro.getCategoria().getId());
    }

    private <T> T escribir(Escritura<T> trabajo) {
        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                T resultado = trabajo.ejecutar(con);
                con.commit();
                return resultado;
            } catch (SQLException | RuntimeException error) {
                try {
                    con.rollback();
                } catch (SQLException falloRollback) {
                    error.addSuppressed(falloRollback);
                }
                throw error;
            }
        } catch (SQLException error) {
            throw ConflictoDatosException.traducir(
                    new IllegalStateException("Error al modificar Biblioteca", error));
        }
    }

    @FunctionalInterface
    private interface Escritura<T> {
        T ejecutar(Connection con) throws SQLException;
    }
}
