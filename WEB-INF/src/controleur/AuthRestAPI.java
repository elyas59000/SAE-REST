package controleur;

import dao.UserDAO;
import dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Base64;


@WebServlet("/auth/token")
public class AuthRestAPI extends HttpServlet {

    private UserDAO userDao;

    public AuthRestAPI() {
        this.userDao = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String auth = req.getHeader("Authorization");
        
        if (auth == null || !auth.startsWith("Basic ")) {
            resp.setHeader("WWW-Authenticate", "Basic realm=\"Ecodrop Authentification\"");
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String base64Token = auth.substring("Basic".length()).trim();
        String decoded = new String(Base64.getDecoder().decode(base64Token), StandardCharsets.UTF_8);
        String[] parts = decoded.split(":");
        
        User user = userDao.findByLoginAndPassword(parts[0], parts[1]);
        
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Identifiants invalides");
            return;
        }

        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();
        out.print("{token: " + base64Token + ", role: " + user.getRole() + "}");
    }
}