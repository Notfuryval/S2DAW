package es.azarquiel.dwes.dao;

import java.sql.SQLException;

public final class ConflictoDatosException extends RuntimeException {
    public ConflictoDatosException(Throwable cause) {
        super(cause);
    }

    public static RuntimeException traducir(RuntimeException error) {
        for (Throwable causa = error; causa != null; causa = causa.getCause()) {
            if (causa instanceof SQLException sql
                    && (sql.getErrorCode() == 1 || sql.getErrorCode() == 2291
                    || sql.getErrorCode() == 2292)) {
                return new ConflictoDatosException(error);
            }
        }
        return error;
    }
}
