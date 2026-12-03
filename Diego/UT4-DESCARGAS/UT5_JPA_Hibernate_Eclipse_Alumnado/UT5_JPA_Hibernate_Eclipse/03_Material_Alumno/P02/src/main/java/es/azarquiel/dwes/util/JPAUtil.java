package es.azarquiel.dwes.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JPAUtil {
    private JPAUtil() {
    }

    // El main o el listener es responsable de cerrar esta factoría.
    public static EntityManagerFactory crearFactoria() {
        return Persistence.createEntityManagerFactory(
                "DwesUT5", ConfigOracle.propiedadesJpa());
    }
}
