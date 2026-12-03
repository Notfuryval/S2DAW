package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import java.math.BigDecimal;
import java.util.List;

public interface OrdenDAO {
    List<Orden> findAll();
    Orden findById(long id);
    Long insert(String descripcion, BigDecimal importe, long tallerId);
    boolean update(long id, String descripcion, BigDecimal importe);
    boolean delete(long id);
    List<Taller> findTalleres();
}
