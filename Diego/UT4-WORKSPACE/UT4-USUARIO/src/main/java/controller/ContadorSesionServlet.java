package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/demo/contador")
public class ContadorSesionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("contadorPeticion", 1);

        HttpSession session = request.getSession();
        Integer visitas = (Integer) session.getAttribute("visitas");
        visitas = visitas == null ? 1 : visitas + 1;
        session.setAttribute("visitas", visitas);

        request.setAttribute("idSesion", session.getId());
        request.setAttribute("sesionNueva", session.isNew());
        request.getRequestDispatcher("/WEB-INF/views/contador.jsp").forward(request, response);
    }
}
