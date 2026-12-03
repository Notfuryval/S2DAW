package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import java.util.List;

public interface CatalogoDAO {
    List<Autor> findAutores();
    List<Categoria> findCategorias();
}
