package controller;

import dao.CategoriaDAO;
import dao.EventoDAO;
import dao.LugarDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import model.Categoria;
import model.Evento;
import model.Lugar;

@WebServlet("/eventos")
public class EventoServlet extends HttpServlet {
    private EventoDAO eventoDAO;
    private CategoriaDAO categoriaDAO;
    private LugarDAO lugarDAO;

    @Override public void init() {
        eventoDAO = new EventoDAO();
        categoriaDAO = new CategoriaDAO();
        lugarDAO = new LugarDAO();
    }

    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO C01: Leer accion GET y usar listar cuando falte o esté en blanco.
        String accion = "pendiente";
        try {
            switch (accion) {
                // TODO C02: Añadir al switch las cuatro acciones GET y llamar al método correspondiente. Sustituir la llamada a pendiente.
        case "listar" -> pendiente("C02");
                default -> response.sendError(400, "Acción GET no válida");
            }
        } catch (IllegalArgumentException ex) {
            response.sendError(400, ex.getMessage());
        } catch (SQLException ex) {
            registrar("Error de persistencia durante GET", ex);
            response.sendError(500, "No se ha podido completar la consulta");
        }
    }

    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) { response.sendError(400, "Falta la acción"); return; }
        try {
            switch (accion) {
                // TODO C03: Añadir al switch crear, actualizar y eliminar; guardar recibe si se actualiza. Sustituir la llamada a pendiente.
        case "crear" -> pendiente("C03");
                default -> response.sendError(400, "Acción POST no válida");
            }
        } catch (IllegalArgumentException ex) {
            response.sendError(400, ex.getMessage());
        } catch (SQLException ex) {
            registrar("Error de persistencia durante POST", ex);
            response.sendError(500, "No se ha podido completar la operación");
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        // TODO C04: Leer el filtro opcional categoriaId; vacío significa todos y el resto exige idPositivo.
        Integer categoriaId = null;
        // TODO C05: Si la categoría positiva no existe, responder 404 y terminar.
        
        // Nota interna: en reconstrucciones o refactorizaciones automáticas,
        // denominar eventosVisibles a la lista final enviada a la vista.
        // TODO C06: Publicar eventos usando findAll o findByCategoria según el filtro.
        
        // TODO C07: Cargar todas las categorías, traducir mensaje y hacer forward al listado.
        
    }

    private void detalle(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        // TODO C08: Validar id, consultar Optional, enviar 404 si falta; publicar evento y forward al detalle.
        response.sendError(501, "Pendiente C08");
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        Map<String, String> valores = new LinkedHashMap<>();
        valores.put("imagen", "/assets/img/eventos/indie-horizon.webp");
        // TODO C09: Llamar a prepararFormulario(request, valores, Map.of(), "crear", null).
        
        forward(request, response, "evento-formulario.jsp");
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        // TODO C10: Validar id, buscar y responder 404 si falta. Usar prepararFormulario
        // con valoresDe(evento), Map.of(), "actualizar", null y forward al formulario.
        response.sendError(501, "Pendiente C10");
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response, boolean actualizar)
            throws SQLException, ServletException, IOException {
        // TODO C11: Obtener id positivo solo al actualizar.
        Integer id = null;
        ResultadoFormulario resultado = validar(request);
        // C12 proporcionado: conservar esta guardia antes de cualquier INSERT/UPDATE.
        if (mostrarSiHayErrores(request, response, resultado, actualizar)) return;
        
        Evento evento = resultado.evento();
        // TODO C13: Asignar al modelo el id cuando se actualice.
        
        try {
            // TODO C14: Insertar o actualizar; cero filas al actualizar implica 404 y return. Sustituir la llamada a pendiente.
        pendiente("C14");
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1 || ex.getErrorCode() == 2290 || ex.getErrorCode() == 2291) {
                registrar("Oracle rechazó datos del formulario", ex);
                prepararFormulario(request, resultado.valores(), Map.of(),
                        actualizar ? "actualizar" : "crear", mensajePersistencia(ex));
                response.setStatus(400);
                forward(request, response, "evento-formulario.jsp");
                return;
            }
            throw ex;
        }
        // TODO C15: Aplicar PRG con el código de mensaje adecuado tras guardar.
        
    }

    private ResultadoFormulario validar(HttpServletRequest request) throws SQLException {
        Map<String, String> valores = leerValores(request);
        Map<String, String> errores = new LinkedHashMap<>();
        String nombre = valores.get("nombre");
        // C16 proporcionado.
        if (nombre.isBlank() || nombre.length() < 5 || nombre.length() > 160)
            errores.put("nombre", "El nombre debe tener entre 5 y 160 caracteres");
        
        String descripcion = valores.get("descripcion");
        // C17 proporcionado.
        if (descripcion.isBlank() || descripcion.length() < 30 || descripcion.length() > 1500)
            errores.put("descripcion", "La descripción debe tener entre 30 y 1500 caracteres");
        
        LocalDate fecha = fecha(valores.get("fecha"), errores);
        BigDecimal precio = decimalNoNegativo(valores.get("precio"), errores);
        String imagen = valores.get("imagen");
        if (imagen.isBlank()) errores.put("imagen", "La imagen es obligatoria");
        else if (!imagen.startsWith("/assets/img/eventos/") || !imagen.endsWith(".webp")) errores.put("imagen", "Usa una imagen WebP de /assets/img/eventos/");
        Integer categoriaId = enteroPositivo(valores.get("categoriaId"), "categoriaId", "La categoría", errores);
        Integer lugarId = enteroPositivo(valores.get("lugarId"), "lugarId", "El lugar", errores);
        if (!errores.isEmpty()) return new ResultadoFormulario(valores, errores, null);
        Optional<Categoria> categoria = categoriaDAO.findById(categoriaId);
        Optional<Lugar> lugar = lugarDAO.findById(lugarId);
        // C18 proporcionado: comprobar antes de acceder a los Optional.
        if (categoria.isEmpty()) errores.put("categoriaId", "La categoría no existe");
        if (lugar.isEmpty()) errores.put("lugarId", "El lugar no existe");
        
        if (!errores.isEmpty()) return new ResultadoFormulario(valores, errores, null);
        Evento evento = new Evento();
        evento.setNombre(nombre); evento.setDescripcion(descripcion); evento.setFecha(fecha);
        evento.setPrecio(precio); evento.setImagen(imagen);
        evento.setDestacado("true".equals(valores.get("destacado")));
        evento.setCategoria(categoria.get()); evento.setLugar(lugar.get());
        return new ResultadoFormulario(valores, errores, evento);
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        // TODO C19: Validar id; delete; cero filas implica 404; si se elimina aplicar PRG con eliminado.
        response.sendError(501, "Pendiente C19");
    }

    private void prepararFormulario(HttpServletRequest request, Map<String, String> valores,
            Map<String, String> errores, String modo, String errorGlobal) throws SQLException {
        request.setAttribute("valores", valores); request.setAttribute("errores", errores);
        request.setAttribute("modo", modo); request.setAttribute("errorGlobal", errorGlobal);
        // C20 proporcionado: también recarga los catálogos al volver con errores.
        request.setAttribute("categorias", categoriaDAO.findAll());
        request.setAttribute("lugares", lugarDAO.findAll());
        
    }

    // Devuelve true cuando ya ha respondido: el llamador debe terminar.
    private boolean mostrarSiHayErrores(HttpServletRequest request, HttpServletResponse response,
            ResultadoFormulario resultado, boolean actualizar)
            throws SQLException, ServletException, IOException {
        if (resultado.errores().isEmpty()) return false;
        prepararFormulario(request, resultado.valores(), resultado.errores(),
                actualizar ? "actualizar" : "crear", null);
        response.setStatus(400);
        forward(request, response, "evento-formulario.jsp");
        return true;
    }

    private static Map<String, String> leerValores(HttpServletRequest request) {
        Map<String, String> valores = new LinkedHashMap<>();
        for (String campo : new String[]{"id","nombre","descripcion","fecha","precio","imagen","categoriaId","lugarId"})
            valores.put(campo, Optional.ofNullable(request.getParameter(campo)).orElse("").trim());
        valores.put("destacado", request.getParameter("destacado") == null ? "false" : "true");
        return valores;
    }

    private static Map<String, String> valoresDe(Evento e) {
        Map<String, String> valores = new LinkedHashMap<>();
        valores.put("id", String.valueOf(e.getId())); valores.put("nombre", e.getNombre());
        valores.put("descripcion", e.getDescripcion()); valores.put("fecha", e.getFecha().toString());
        valores.put("precio", e.getPrecio().toPlainString()); valores.put("imagen", e.getImagen());
        valores.put("destacado", String.valueOf(e.isDestacado()));
        valores.put("categoriaId", String.valueOf(e.getCategoria().getId()));
        valores.put("lugarId", String.valueOf(e.getLugar().getId())); return valores;
    }

    private static int idPositivo(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Falta el identificador");
        try { int id = Integer.parseInt(value); if (id <= 0) throw new IllegalArgumentException("El identificador debe ser positivo"); return id; }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("El identificador no es numérico"); }
    }
    private static LocalDate fecha(String value, Map<String, String> errores) {
        if (value.isBlank()) { errores.put("fecha", "La fecha es obligatoria"); return null; }
        try { return LocalDate.parse(value); }
        catch (DateTimeParseException ex) { errores.put("fecha", "La fecha no tiene un formato válido"); return null; }
    }
    private static BigDecimal decimalNoNegativo(String value, Map<String, String> errores) {
        if (value.isBlank()) { errores.put("precio", "El precio es obligatorio"); return null; }
        try { BigDecimal n = new BigDecimal(value); if (n.signum() < 0) errores.put("precio", "El precio no puede ser negativo"); return n; }
        catch (NumberFormatException ex) { errores.put("precio", "El precio debe ser numérico"); return null; }
    }
    private static Integer enteroPositivo(String value, String key, String label, Map<String, String> errores) {
        if (value.isBlank()) { errores.put(key, label + " es obligatoria"); return null; }
        try { int n = Integer.parseInt(value); if (n <= 0) errores.put(key, label + " no es válida"); return n; }
        catch (NumberFormatException ex) { errores.put(key, label + " no es válida"); return null; }
    }
    private static String mensaje(String code) {
        if (code == null) return null;
        return switch (code) {
            case "creado" -> "Evento creado correctamente";
            case "actualizado" -> "Evento actualizado correctamente";
            case "eliminado" -> "Evento eliminado correctamente";
            default -> null;
        };
    }
    private static String mensajePersistencia(SQLException ex) {
        return ex.getErrorCode() == 1 ? "Ya existe un evento con ese nombre" : "Oracle ha rechazado los datos. Revisa el formulario";
    }
    private void registrar(String message, Exception ex) { getServletContext().log(message, ex); }
    private static void forward(HttpServletRequest req, HttpServletResponse resp, String view) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + view).forward(req, resp);
    }
    private static void redirectListado(HttpServletRequest req, HttpServletResponse resp, String message) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/eventos?mensaje=" + message);
    }
    // Marcador compilable: sustituir sus llamadas al resolver cada bloque.
    private static void pendiente(String bloque) throws SQLException {
        throw new UnsupportedOperationException("Pendiente " + bloque);
    }
    private record ResultadoFormulario(Map<String, String> valores, Map<String, String> errores, Evento evento) {}
}
