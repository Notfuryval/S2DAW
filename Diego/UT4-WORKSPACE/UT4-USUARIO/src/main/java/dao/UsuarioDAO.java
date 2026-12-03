package dao;

import conexion.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Optional;
import model.Usuario;

public class UsuarioDAO {

    public Optional<Usuario> buscarActivoPorEmail(String email) throws SQLException {
        String sql = """
                SELECT id, nombre, email, password_hash, rol
                FROM ut4_usuario
                WHERE LOWER(email) = ? AND activo = 1
                """;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email.toLowerCase(Locale.ROOT));
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next()
                        ? Optional.of(mapearUsuario(resultSet))
                        : Optional.empty();
            }
        }
    }

    private Usuario mapearUsuario(ResultSet resultSet) throws SQLException {
        return new Usuario(
                resultSet.getInt("id"),
                resultSet.getString("nombre"),
                resultSet.getString("email"),
                resultSet.getString("password_hash"),
                resultSet.getString("rol")
        );
    }
}
