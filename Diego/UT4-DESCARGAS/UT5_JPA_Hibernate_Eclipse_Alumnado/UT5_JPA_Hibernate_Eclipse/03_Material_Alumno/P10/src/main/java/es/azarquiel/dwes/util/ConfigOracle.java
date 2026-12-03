package es.azarquiel.dwes.util;

import java.util.Map;

public final class ConfigOracle {
    private ConfigOracle() {
    }

    public static String url() { return variable("DWES_ORACLE_URL"); }
    public static String usuario() { return variable("DWES_ORACLE_USER"); }
    public static String password() { return variable("DWES_ORACLE_PASSWORD"); }

    public static Map<String, Object> propiedadesJpa() {
        return Map.of(
                "jakarta.persistence.jdbc.url", url(),
                "jakarta.persistence.jdbc.user", usuario(),
                "jakarta.persistence.jdbc.password", password()
        );
    }

    private static String variable(String clave) {
        String valor = System.getenv(clave);
        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException("Falta la variable " + clave);
        }
        return valor;
    }
}
