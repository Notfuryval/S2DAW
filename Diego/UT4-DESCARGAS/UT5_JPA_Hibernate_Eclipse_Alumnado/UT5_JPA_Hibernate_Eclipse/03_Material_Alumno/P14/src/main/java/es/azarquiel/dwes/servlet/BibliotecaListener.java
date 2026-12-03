package es.azarquiel.dwes.servlet;

import es.azarquiel.dwes.dao.*;
import es.azarquiel.dwes.util.ConnectionFactory;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import javax.sql.DataSource;

@WebListener
public class BibliotecaListener implements ServletContextListener {
    private EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent evento) {
        ServletContext contexto = evento.getServletContext();
        String modo = System.getenv("DWES_PERSISTENCIA");
        if (modo == null || modo.isBlank()) {
            modo = "jdbc"; // TODO hacer JPA la opción por defecto tras verificar ambas rutas.
        }
        switch (modo) {
            case "jdbc" -> {
                DataSource dataSource = ConnectionFactory.crearDataSource();
                contexto.setAttribute("libroDAO", new LibroDAOImpl(dataSource));
                contexto.setAttribute("catalogoDAO", new CatalogoDAOJdbc(dataSource));
            }
            case "jpa" -> {
                emf = JPAUtil.crearFactoria();
                contexto.setAttribute("libroDAO", new LibroDAOJpa(emf));
                contexto.setAttribute("catalogoDAO", new CatalogoDAOJpa(emf));
            }
            default -> throw new IllegalArgumentException("DWES_PERSISTENCIA admite jdbc o jpa");
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
