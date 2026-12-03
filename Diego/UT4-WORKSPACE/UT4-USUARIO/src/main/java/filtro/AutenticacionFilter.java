package filtro;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.UsuarioSesion;

@WebFilter("/privado/*")
public class AutenticacionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        // TODO 5: recupera la sesión sin crearla. Si no contiene "usuarioSesion",
        // redirige a /login?motivo=acceso y termina con return. Si existe, permite
        // continuar mediante chain.doFilter(...).

        // AMPLIACIÓN R1: antes de continuar, si la ruta es /privado/admin,
        // exige que el UsuarioSesion tenga rol ADMIN; en caso contrario, responde 403.

        chain.doFilter(request, response);
    }
}
