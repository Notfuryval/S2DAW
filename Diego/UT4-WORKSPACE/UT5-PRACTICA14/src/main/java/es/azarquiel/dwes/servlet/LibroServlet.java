package es.azarquiel.dwes.servlet;

import es.azarquiel.dwes.dao.*;
import es.azarquiel.dwes.modelo.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@WebServlet("/libros")
public class LibroServlet extends HttpServlet {
    private LibroDAO libroDAO;
    private CatalogoDAO catalogoDAO;

    @Override
    public void init() {
        libroDAO = (LibroDAO) getServletContext().getAttribute("libroDAO");
        catalogoDAO = (CatalogoDAO) getServletContext().getAttribute("catalogoDAO");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        try {
            switch (accion == null ? "listar" : accion) {
                case "listar" -> listar(req, resp);
                case "detalle" -> detalle(req, resp);
                case "nuevo" -> mostrarFormulario(req, resp, null, new FormularioLibro(new Libro()));
                case "editar" -> editar(req, resp);
                default -> resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
        } catch (IllegalArgumentException error) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());
        String accion = req.getParameter("accion");
        try {
            switch (accion == null ? "" : accion) {
                case "insertar" -> guardar(req, resp, null);
                case "actualizar" -> guardar(req, resp, id(req));
                case "eliminar" -> eliminar(req, resp);
                default -> resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
        } catch (IllegalArgumentException error) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (ConflictoDatosException error) {
            resp.sendError(HttpServletResponse.SC_CONFLICT, "La operación entra en conflicto con los datos.");
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("libros", libroDAO.findAll());
        vista(req, resp, "libros.jsp");
    }

    private void detalle(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Libro libro = libroDAO.findById(id(req));
        if (libro == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        req.setAttribute("libro", libro);
        vista(req, resp, "libro-detalle.jsp");
    }

    private void editar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Libro libro = libroDAO.findById(id(req));
        if (libro == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        mostrarFormulario(req, resp, libro.getId(), new FormularioLibro(libro));
    }

    private void mostrarFormulario(HttpServletRequest req, HttpServletResponse resp,
                                   Long id, FormularioLibro form) throws ServletException, IOException {
        req.setAttribute("autores", catalogoDAO.findAutores());
        req.setAttribute("categorias", catalogoDAO.findCategorias());
        mostrar(req, resp, id, form);
    }

    private void guardar(HttpServletRequest req, HttpServletResponse resp, Long id)
            throws ServletException, IOException {
        FormularioLibro form = new FormularioLibro(req);
        List<Autor> autores = catalogoDAO.findAutores();
        List<Categoria> categorias = catalogoDAO.findCategorias();
        try {
            Libro libro = form.convertir(id, autores, categorias);
            if (id == null) {
                libroDAO.insert(libro);
            } else if (!libroDAO.update(libro)) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            redirigir(req, resp);
            return;
        } catch (IllegalArgumentException error) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("error", error.getMessage());
        } catch (ConflictoDatosException error) {
            resp.setStatus(HttpServletResponse.SC_CONFLICT);
            req.setAttribute("error", "ISBN duplicado o referencia de catálogo no disponible.");
        }
        req.setAttribute("autores", autores);
        req.setAttribute("categorias", categorias);
        mostrar(req, resp, id, form);
    }

    private void mostrar(HttpServletRequest req, HttpServletResponse resp,
                         Long id, FormularioLibro form) throws ServletException, IOException {
        req.setAttribute("id", id);
        req.setAttribute("form", form);
        vista(req, resp, "libro-formulario.jsp");
    }

    private void eliminar(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (libroDAO.delete(id(req))) {
            redirigir(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private long id(HttpServletRequest req) {
        long id = Long.parseLong(req.getParameter("id"));
        if (id <= 0) {
            throw new IllegalArgumentException("Identificador inválido");
        }
        return id;
    }

    private void redirigir(HttpServletRequest req, HttpServletResponse resp) {
        resp.setStatus(HttpServletResponse.SC_SEE_OTHER);
        resp.setHeader("Location", resp.encodeRedirectURL(req.getContextPath() + "/libros"));
    }

    private void vista(HttpServletRequest req, HttpServletResponse resp, String jsp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/vistas/" + jsp).forward(req, resp);
    }
}
