package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CatalogoDAOJdbc implements CatalogoDAO {
    private final DataSource dataSource;

    public CatalogoDAOJdbc(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Autor> findAutores() {
        return consultar("SELECT id,nombre FROM autor ORDER BY nombre", rs -> {
            Autor autor = new Autor();
            autor.setId(rs.getLong("id"));
            autor.setNombre(rs.getString("nombre"));
            return autor;
        });
    }

    @Override
    public List<Categoria> findCategorias() {
        return consultar("SELECT id,nombre FROM categoria ORDER BY nombre", rs -> {
            Categoria categoria = new Categoria();
            categoria.setId(rs.getLong("id"));
            categoria.setNombre(rs.getString("nombre"));
            return categoria;
        });
    }

    private <T> List<T> consultar(String sql, Mapeo<T> mapeo) {
        List<T> datos = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                datos.add(mapeo.convertir(rs));
            }
            return datos;
        } catch (SQLException error) {
            throw new IllegalStateException("No se pudo consultar el catálogo", error);
        }
    }

    @FunctionalInterface
    private interface Mapeo<T> {
        T convertir(ResultSet rs) throws SQLException;
    }
}
