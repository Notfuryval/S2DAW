package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;
import es.azarquiel.dwes.dao.LibroDAOJpa;

public class PruebaLibroDAO {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            LibroDAOJpa dao = new LibroDAOJpa(emf);
            Libro libro = DatosPrueba.nuevo("Desde el DAO");
            Long id = dao.insert(libro);
            try {
                libro.setTitulo("Actualizado desde DAO");
                if (!dao.update(libro)) {
                    throw new IllegalStateException("No se pudo actualizar");
                }
                System.out.println(dao.findById(id).getTitulo());
                System.out.println("Coincidencias: " + dao.buscar("actualizado").size());
            } finally {
                dao.delete(id);
            }
            System.out.println("Tras eliminar: " + dao.findById(id));
        }
    }


}
