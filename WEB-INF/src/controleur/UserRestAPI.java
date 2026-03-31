package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import dao.UserDAO;
import dto.User;
import dto.UserScore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.SecurityUtil;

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
            List<UserScore> liste = dao.leaderboard();
            String formatString = objectMapper.writeValueAsString(liste);
            out.print(formatString);
        }else{
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        
               
    }

    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String info = req.getPathInfo();
        if(info == null || info.equals("/")){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        String[] splits = info.split("/");

        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String role = SecurityUtil.getRole(req);
        if(role == null){
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(splits[1]);
            
        } catch (NumberFormatException nb) {
            nb.printStackTrace();
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        

        String formatClient = req.getHeader("Content-type");
        ObjectMapper mapper = new ObjectMapper();
        ObjectMapper mapperRetour = new ObjectMapper();
        if(formatClient != null && formatClient.contains("application/xml")){
            mapper = new XmlMapper();
        }

        String formatRetour = req.getHeader("Accept");
        
        if(formatRetour != null && formatRetour.contains("application/xml")){
            resp.setContentType("application/xml;charset=UTF-8");
            mapperRetour = new XmlMapper();
        }else{
            resp.setContentType("application/json;charset=UTF-8");
        }
        PrintWriter out = resp.getWriter();

        try{
            User actualUser = mapper.readValue(req.getInputStream(),User.class);
            User existingUser = dao.findById(id);
            if(existingUser == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            actualUser.setId(id);     
            dao.modify(actualUser);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualUser));

        }catch(Exception e){
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        
    }

    @Override
    protected void doPatch(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String info = req.getPathInfo();
        if(info == null || info.equals("/")){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        String[] splits = info.split("/");

        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String role = SecurityUtil.getRole(req);
        if(role == null){
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(splits[1]);
            
        } catch (NumberFormatException nb) {
            nb.printStackTrace();
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        

        String formatClient = req.getHeader("Content-type");
        ObjectMapper mapper = new ObjectMapper();
        ObjectMapper mapperRetour = new ObjectMapper();
        if(formatClient != null && formatClient.contains("application/xml")){
            mapper = new XmlMapper();
        }

        String formatRetour = req.getHeader("Accept");
        
        if(formatRetour != null && formatRetour.contains("application/xml")){
            resp.setContentType("application/xml;charset=UTF-8");
            mapperRetour = new XmlMapper();
        }else{
            resp.setContentType("application/json;charset=UTF-8");
        }
        PrintWriter out = resp.getWriter();

        try{
            User actualUser = mapper.readValue(req.getInputStream(),User.class);
            User existingUser = dao.findById(id);
            if(existingUser == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND); 
                return;
            }
            actualUser.setId(id);
            if(actualUser.getLogin() == null){
                actualUser.setLogin(existingUser.getLogin());
            }
            if(actualUser.getPassword() == null){
                actualUser.setPassword(existingUser.getPassword());
            }

            if(actualUser.getRole() == null){
                actualUser.setRole(existingUser.getRole());
            }


            
            dao.modify(actualUser);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualUser));

        }catch(Exception e){
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        
    }
}
