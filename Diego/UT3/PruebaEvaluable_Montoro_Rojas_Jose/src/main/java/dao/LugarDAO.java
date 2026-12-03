package dao;

import conexion.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Lugar;

public class LugarDAO {
    public List<Lugar> findAll() throws SQLException {
        String sql = "SELECT id lugar_id, nombre lugar_nombre, ciudad lugar_ciudad, direccion lugar_direccion FROM lugar ORDER BY ciudad, nombre";
        List<Lugar> resultado = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) resultado.add(mapearLugar(rs));
        }
        return resultado;
    }
    public Optional<Lugar> findById(int id) throws SQLException {
        String sql = "SELECT id lugar_id, nombre lugar_nombre, ciudad lugar_ciudad, direccion lugar_direccion FROM lugar WHERE id = ?";
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? Optional.of(mapearLugar(rs)) : Optional.empty(); }
        }
    }

private Lugar mapearLugar(ResultSet rs) throws SQLException {
        return new Lugar(rs.getInt("lugar_id"), rs.getString("lugar_nombre"),
                rs.getString("lugar_ciudad"), rs.getString("lugar_direccion"));
    }
}
