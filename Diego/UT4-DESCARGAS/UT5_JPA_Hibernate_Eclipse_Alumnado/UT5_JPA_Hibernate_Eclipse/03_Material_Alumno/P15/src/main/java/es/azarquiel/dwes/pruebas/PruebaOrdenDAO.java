package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.dao.OrdenDAO;
import es.azarquiel.dwes.dao.OrdenDAOJpa;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceException;
import java.math.BigDecimal;

public class PruebaOrdenDAO {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            OrdenDAO dao = new OrdenDAOJpa(emf);
            long id = dao.insert("Ajuste de frenos", new BigDecimal("25.00"), 1L);
            try {
                exigir("Taller Centro".equals(dao.findById(id).getTaller().getNombre()),
                        "La asociación debe poder leerse fuera del DAO");
                exigir(dao.findAll().stream().anyMatch(o -> o.getId() == id),
                        "La orden debe aparecer en el listado");
                exigir(dao.update(id, "Ajuste revisado", new BigDecimal("40.50")),
                        "La edición debe encontrar la orden");
                exigir(dao.findById(id).getImporte().compareTo(new BigDecimal("40.50")) == 0,
                        "La edición debe quedar confirmada");
                try {
                    dao.update(id, "Edición que debe revertirse", new BigDecimal("-1.00"));
                    throw new IllegalStateException("Oracle debe rechazar el importe negativo");
                } catch (PersistenceException error) {
                    if (!esImporteNegativo(error)) {
                        throw error;
                    }
                    exigir("Ajuste revisado".equals(dao.findById(id).getDescripcion()),
                            "Tras rollback debe conservarse el valor confirmado");
                    exigir(dao.findById(id).getImporte()
                                    .compareTo(new BigDecimal("40.50")) == 0,
                            "Tras rollback debe conservarse el importe confirmado");
                    System.out.println("Rollback verificado");
                }
            } finally {
                exigir(dao.delete(id), "El borrado debe encontrar la orden");
            }
            exigir(dao.findById(id) == null, "La orden eliminada no debe seguir visible");
            exigir(dao.findTalleres().stream().anyMatch(t -> t.getId() == 1L),
                    "Borrar una orden no debe borrar un taller");
            System.out.println("CRUD y relación verificados");
        }
    }


    private static boolean esImporteNegativo(PersistenceException error) {
        for (Throwable causa = error; causa != null; causa = causa.getCause()) {
            if (causa instanceof java.sql.SQLException sql
                    && (sql.getErrorCode() == 2290 || sql.getErrorCode() == 23513)
                    && sql.getMessage() != null
                    && sql.getMessage().toUpperCase(java.util.Locale.ROOT)
                          .contains("CK_UT5_ORDEN_IMPORTE")) {
                return true;
            }
        }
        return false;
    }

    private static void exigir(boolean condicion, String motivo) {
        if (!condicion) {
            throw new IllegalStateException(motivo);
        }
    }
}
