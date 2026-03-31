package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import dao.CollectionPointDAO;
import dto.Point;
import dto.PointStatus;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.SecurityUtil;

@WebServlet("/points/*")
public class CollectionPointRestAPI extends HttpServlet{

    private CollectionPointDAO dao;

    public CollectionPointRestAPI() {
        this.dao = new CollectionPointDAO();
    }



    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String format = req.getHeader("Accept");
        ObjectMapper objectMapper = new ObjectMapper();
        if(format != null && format.contains("application/xml")){
            resp.setContentType("application/xml;charset=UTF-8");
            objectMapper = new XmlMapper();
        }else{
            resp.setContentType("application/json;charset=UTF-8");
        }
        
        PrintWriter out = resp.getWriter();
        String info = req.getPathInfo();
        System.out.println("  PathInfo: " + info);
        List<Point> liste;

        if(info == null || info.equals("/")){
            liste = dao.findAll();
            String formatString = objectMapper.writeValueAsString(liste);
            out.print(formatString);
            return;
        }

        String[] splits = info.split("/");
        int id;
        if(splits.length == 2 && splits[1].equals("overloaded")){
            String role = SecurityUtil.getRole(req);
            if(role == null){
              resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);  
              return;
            }
            if (!"ADMIN".equals(role)){
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            liste = dao.findAllOverloaded();
            String formatString = objectMapper.writeValueAsString(liste);
            out.print(formatString);
        }else{
            try{
                id = Integer.parseInt(splits[1]);
                Point e = dao.findById(id);
                if(e == null){
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                }else if(splits.length == 2){
                    out.print(objectMapper.writeValueAsString(e));         
                }else if(splits.length == 3 && splits[2].equals("status")){
                    PointStatus pStatus = dao.findStatusById(id);
                    out.print(objectMapper.writeValueAsString(pStatus));


                }else{
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);

                }

            }catch(NumberFormatException nb){
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                
            }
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
            Point actualPoint = mapper.readValue(req.getInputStream(),Point.class);
            Point existingPoint = dao.findById(id);
            if(existingPoint == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            actualPoint.setId(id);   
            actualPoint.setAcceptedTypes(dao.acceptedTypes(id));  
            dao.modify(actualPoint);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualPoint));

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
            Point actualPoint = mapper.readValue(req.getInputStream(),Point.class);
            Point existingPoint = dao.findById(id);
            if(existingPoint == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND); 
                return;
            }
            actualPoint.setId(id);
            if(actualPoint.getAdresse() == null){
                actualPoint.setAdresse(existingPoint.getAdresse());
            }
            if(actualPoint.getCapaciteMax() == 0){
                actualPoint.setCapaciteMax(existingPoint.getCapaciteMax());
            }
            
            actualPoint.setAcceptedTypes(dao.acceptedTypes(id));  
            
            dao.modify(actualPoint);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualPoint));

        }catch(Exception e){
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String info = req.getPathInfo();
        if(info == null || info.equals("/")){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        String[] splits = info.split("/");

        if(splits.length != 3){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String role = SecurityUtil.getRole(req);
        if(role == null){
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        if (!role.equals("ADMIN")){
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        int id;
        try{
            id = Integer.parseInt(splits[1]);
        }catch(NumberFormatException nb){
            nb.printStackTrace();
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        if(!splits[2].equals("clear")){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try{
            Point existing = dao.findById(id);
            if(existing == null){
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            dao.delete(id);
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);

        }catch(Exception e){
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_CONFLICT);

        }
        
    }
    
}
 