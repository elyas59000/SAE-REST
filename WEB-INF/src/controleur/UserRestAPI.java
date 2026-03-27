package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import dao.CollectionPointDAO;
import dao.UserDAO;
import dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users/*")
public class UserRestAPI extends HttpServlet {


    private UserDAO dao;

    public UserRestAPI(){
        dao = new UserDAO();
    }   

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        String format = req.getHeader("Accept");
        ObjectMapper objectMapper = new ObjectMapper();
        if(format != null && format.contains("application/xml")){
            resp.setContentType("application/xml;charset=UTF-8");
            objectMapper = new XmlMapper();
        }else{
            resp.setContentType("application/json;charset=UTF-8");
        }

        String info = req.getPathInfo();
        if(info == null || info.equals("/")){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String[] splits = info.split("/");
        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        PrintWriter out = resp.getWriter();
        if(splits[1].equals("leaderboard")){
            List<User> liste = dao.leaderboard();
            String formatString = objectMapper.writeValueAsString(liste);
            out.print(formatString);
        }else{
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        
               
    }
}
