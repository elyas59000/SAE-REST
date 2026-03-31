package utils;

import dao.UserDAO;
import dto.User;
import jakarta.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class SecurityUtil {

    public static String getRole(HttpServletRequest req) {
        String auth = req.getHeader("Authorization");
        
        if (auth == null || !auth.startsWith("Basic")) {
            return null; 
        }

        try {
            String base64Token = auth.substring("Basic".length()).trim();
            String decoded = new String(Base64.getDecoder().decode(base64Token), StandardCharsets.UTF_8);
            String[] parts = decoded.split(":");
            
            if (parts.length == 2) {
                UserDAO dao = new UserDAO();
                User user = dao.findByLoginAndPassword(parts[0], parts[1]);
                if (user != null) {
                    return user.getRole();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; 
    }
}