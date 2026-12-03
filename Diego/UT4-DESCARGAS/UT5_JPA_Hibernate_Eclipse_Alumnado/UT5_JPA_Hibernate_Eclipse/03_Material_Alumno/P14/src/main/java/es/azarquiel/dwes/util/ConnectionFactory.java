package es.azarquiel.dwes.util;

import oracle.jdbc.pool.OracleDataSource;
import javax.sql.DataSource;
import java.sql.SQLException;

public final class ConnectionFactory {
    private ConnectionFactory() {
    }

    public static DataSource crearDataSource() {
        try {
            OracleDataSource dataSource = new OracleDataSource();
            dataSource.setURL(ConfigOracle.url());
            dataSource.setUser(ConfigOracle.usuario());
            dataSource.setPassword(ConfigOracle.password());
            return dataSource;
        } catch (SQLException error) {
            throw new IllegalStateException("No se pudo configurar el DataSource Oracle", error);
        }
    }
}
