package dao;

import conexion.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Categoria;

public class CategoriaDAO {
    public List<Categoria> findAll() throws SQLException {
        String sql = "SELECT id categoria_id, nombre categoria_nombre FROM categoria ORDER BY nombre";
        List<Categoria> resultado = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) resultado.add(mapearCategoria(rs));
        }
        return resultado;
    }
    public Optional<Categoria> findById(int id) throws SQLException {
        String sql = "SELECT id categoria_id, nombre categoria_nombre FROM categoria WHERE id = ?";
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? Optional.of(mapearCategoria(rs)) : Optional.empty(); }
        }
    }

private Categoria mapearCategoria(ResultSet rs) throws SQLException {
        return new Categoria(rs.getInt("categoria_id"), rs.getString("categoria_nombre"));
    }
}
