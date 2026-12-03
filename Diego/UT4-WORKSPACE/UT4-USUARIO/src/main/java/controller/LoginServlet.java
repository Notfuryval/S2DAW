package controller;

import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Optional;
import model.Usuario;
import model.UsuarioSesion;
import seguridad.PasswordUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = normalizarEmail(request.getParameter("email"));
        String password = request.getParameter("password");

        if (email.isBlank() || password == null || password.isBlank()) {
            mostrarLogin(request, response, email, "Escribe el correo y la contraseña.");
            return;
        }

        try {
            Optional<Usuario> usuario = validarCredenciales(email, password);
            if (usuario.isEmpty()) {
                mostrarLogin(request, response, email, "Credenciales incorrectas.");
                return;
            }

            iniciarSesion(request, usuario.get());
            // TODO 3: redirige a contextPath + "/privado/panel".
            response.sendRedirect(request.getContextPath() + "/privado/panel");
        } catch (SQLException ex) {
            getServletContext().log("Error al validar las credenciales en Oracle", ex);
            response.sendError(500, "No se ha podido completar el inicio de sesión");
        }
    }

    private Optional<Usuario> validarCredenciales(String email, String password)
            throws SQLException {
        // TODO 1: busca el usuario activo por email y verifica la contraseña
        // con PasswordUtil.verificar(...). Devuelve Optional.empty() cuando falle
        // cualquiera de las dos comprobaciones. No indiques qué dato era incorrecto.
        Optional<Usuario> usuario = usuarioDAO.buscarActivoPorEmail(email);
        if (usuario.isEmpty()) {
            return Optional.empty();
        }
        return PasswordUtil.verificar(password, usuario.get().getPasswordHash()) ? usuario : Optional.empty();
    }

    private void iniciarSesion(HttpServletRequest request, Usuario usuario) {
        // TODO 2: obtiene o crea la HttpSession, renueva su identificador con
        // request.changeSessionId() y guarda un UsuarioSesion en "usuarioSesion".
        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("usuarioSesion", UsuarioSesion.desde(usuario));
    }

    private void mostrarLogin(HttpServletRequest request, HttpServletResponse response,
                              String email, String error)
            throws ServletException, IOException {
        request.setAttribute("email", email);
        request.setAttribute("error", error);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    private static String normalizarEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
    }
}
