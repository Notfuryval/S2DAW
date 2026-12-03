package es.azarquiel.dwes.servlet;

import es.azarquiel.dwes.dao.OrdenDAO;
import es.azarquiel.dwes.modelo.Orden;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

@WebServlet("/ordenes")
public class OrdenServlet extends HttpServlet {
    private OrdenDAO dao;

    @Override
    public void init() {
        dao = (OrdenDAO) getServletContext().getAttribute("ordenDAO");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        try {
            switch (accion == null ? "listar" : accion) {
                case "listar" -> {
                    req.setAttribute("ordenes", dao.findAll());
                    vista(req, resp, "ordenes");
                }
                case "nueva" -> {
                    req.setAttribute("talleres", dao.findTalleres());
                    vista(req, resp, "formulario");
                }
                case "detalle", "editar" -> mostrarOrden(req, resp, accion);
                default -> resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
        } catch (IllegalArgumentException error) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, error.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());
        String accion = req.getParameter("accion");
        try {
            boolean guardado;
            switch (accion == null ? "" : accion) {
                case "insertar" -> guardado = dao.insert(descripcion(req),
                        importe(req), positivo(req, "tallerId")) != null;
                case "actualizar" -> guardado = dao.update(positivo(req, "id"),
                        descripcion(req), importe(req));
                case "eliminar" -> guardado = dao.delete(positivo(req, "id"));
                default -> throw new IllegalArgumentException("Acción incorrecta.");
            }
            if (guardado) {
                resp.setStatus(HttpServletResponse.SC_SEE_OTHER);
                resp.setHeader("Location", resp.encodeRedirectURL(req.getContextPath() + "/ordenes"));
            } else {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (IllegalArgumentException error) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, error.getMessage());
        }
    }

    private void mostrarOrden(HttpServletRequest req, HttpServletResponse resp, String accion)
            throws ServletException, IOException {
        Orden orden = dao.findById(positivo(req, "id"));
        if (orden == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        req.setAttribute("orden", orden);
        vista(req, resp, "editar".equals(accion) ? "formulario" : "detalle");
    }

    private String descripcion(HttpServletRequest req) {
        String valor = req.getParameter("descripcion");
        if (valor == null || valor.isBlank() || valor.strip().length() > 120) {
            throw new IllegalArgumentException("La descripción debe tener entre 1 y 120 caracteres.");
        }
        return valor.strip();
    }

    private BigDecimal importe(HttpServletRequest req) {
        String valor = req.getParameter("importe");
        if (valor == null || !valor.strip().matches("[0-9]{1,6}([.,][0-9]{1,2})?")) {
            throw new IllegalArgumentException("Introduce un importe con hasta dos decimales.");
        }
        return new BigDecimal(valor.strip().replace(',', '.'));
    }

    private long positivo(HttpServletRequest req, String nombre) {
        String valor = req.getParameter(nombre);
        if (valor == null || !valor.matches("[0-9]{1,18}") || Long.parseLong(valor) == 0) {
            throw new IllegalArgumentException("Identificador inválido.");
        }
        return Long.parseLong(valor);
    }

    private void vista(HttpServletRequest req, HttpServletResponse resp, String nombre)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/vistas/" + nombre + ".jsp").forward(req, resp);
    }
}
