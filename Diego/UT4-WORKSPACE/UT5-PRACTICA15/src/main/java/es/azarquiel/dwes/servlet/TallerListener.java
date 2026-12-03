package es.azarquiel.dwes.servlet;

import es.azarquiel.dwes.dao.OrdenDAOJpa;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class TallerListener implements ServletContextListener {
    private EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent evento) {
        emf = JPAUtil.crearFactoria();
        evento.getServletContext().setAttribute("ordenDAO", new OrdenDAOJpa(emf));
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {
        if (emf != null) {
            emf.close();
        }
    }
}
