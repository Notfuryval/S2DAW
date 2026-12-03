package dao;

import conexion.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Categoria;
import model.Evento;
import model.Lugar;

public class EventoDAO {
    private static final String SELECT_BASE = """
        SELECT e.id evento_id, e.nombre evento_nombre, e.descripcion evento_descripcion,
               e.fecha evento_fecha, e.precio evento_precio, e.imagen evento_imagen,
               e.destacado evento_destacado,
               c.id categoria_id, c.nombre categoria_nombre,
               l.id lugar_id, l.nombre lugar_nombre, l.ciudad lugar_ciudad, l.direccion lugar_direccion
        FROM evento e
        JOIN categoria c ON c.id = e.categoria_id
        JOIN lugar l ON l.id = e.lugar_id
        """;
    public List<Evento> findAll() throws SQLException {
        // TODO D01: Consultar SELECT_BASE ordenado por fecha y nombre; recorrer y devolver la lista.
        throw new UnsupportedOperationException("Pendiente D01");
    }
    public List<Evento> findByCategoria(int categoriaId) throws SQLException {
        // TODO D02: Añadir WHERE por categoria_id y el mismo orden; usar parámetro JDBC.
        throw new UnsupportedOperationException("Pendiente D02");
    }
    public Optional<Evento> findById(int id) throws SQLException {
        // TODO D03: Buscar por id con parámetro JDBC; devolver Optional vacío si no existe.
        throw new UnsupportedOperationException("Pendiente D03");
    }
    public int insert(Evento e) throws SQLException {
        // TODO D04: INSERT de los ocho campos sin id; usar bind(ps, e, false) y devolver filas.
        throw new UnsupportedOperationException("Pendiente D04");
    }
    public int update(Evento e) throws SQLException {
        // TODO D05: UPDATE de ocho campos con WHERE id; usar bind(ps, e, true) y devolver filas.
        throw new UnsupportedOperationException("Pendiente D05");
    }
    public int delete(int id) throws SQLException {
        // TODO D06: DELETE con WHERE id parametrizado; devolver filas afectadas.
        throw new UnsupportedOperationException("Pendiente D06");
    }
    private static void bind(PreparedStatement ps, Evento e, boolean includeId) throws SQLException {
        ps.setString(1, e.getNombre()); ps.setString(2, e.getDescripcion());
        ps.setDate(3, java.sql.Date.valueOf(e.getFecha())); ps.setBigDecimal(4, e.getPrecio());
        ps.setString(5, e.getImagen()); ps.setInt(6, e.isDestacado() ? 1 : 0);
        ps.setInt(7, e.getCategoria().getId()); ps.setInt(8, e.getLugar().getId());
        if (includeId) ps.setInt(9, e.getId());
    }

private Evento mapearEvento(ResultSet rs) throws SQLException {
        Evento evento = new Evento();
        evento.setId(rs.getInt("evento_id"));
        evento.setNombre(rs.getString("evento_nombre"));
        evento.setDescripcion(rs.getString("evento_descripcion"));
        evento.setFecha(rs.getDate("evento_fecha").toLocalDate());
        evento.setPrecio(rs.getBigDecimal("evento_precio"));
        evento.setImagen(rs.getString("evento_imagen"));
        evento.setDestacado(rs.getInt("evento_destacado") == 1);
        evento.setCategoria(mapearCategoria(rs));
        evento.setLugar(mapearLugar(rs));
        return evento;
    }

private Categoria mapearCategoria(ResultSet rs) throws SQLException {
        return new Categoria(rs.getInt("categoria_id"), rs.getString("categoria_nombre"));
    }

private Lugar mapearLugar(ResultSet rs) throws SQLException {
        return new Lugar(rs.getInt("lugar_id"), rs.getString("lugar_nombre"),
                rs.getString("lugar_ciudad"), rs.getString("lugar_direccion"));
    }
}
