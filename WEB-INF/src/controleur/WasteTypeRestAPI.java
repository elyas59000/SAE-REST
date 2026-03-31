package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import dao.IdNotExistsException;
import dao.WasteDAO;
import dto.WasteType;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.SecurityUtil;


@WebServlet("/waste-types/*")
public class WasteTypeRestAPI extends HttpServlet {
    
    private WasteDAO wasteDao;

    public WasteTypeRestAPI(){
        this.wasteDao = new WasteDAO();
        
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
        

        PrintWriter out = resp.getWriter();

        String info = req.getPathInfo();
        System.out.println("  PathInfo: " + info);

        if(info == null || info.equals("/")){
            List<WasteType> liste = wasteDao.findAll();
            String formatString = objectMapper.writeValueAsString(liste);
            out.print(formatString);
            return;
        }

        String[] splits = info.split("/");
        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        int id;
        try{
            id = Integer.parseInt(splits[1]);

        }catch(NumberFormatException nb){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;

        }
            
        WasteType e = wasteDao.findById(id);
        if(e == null){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }else{
            out.print(objectMapper.writeValueAsString(e));
            
        }
        
        return;
    }

    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String role = SecurityUtil.getRole(req);
        if(role == null){
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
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
            WasteType newWasteType = mapper.readValue(req.getInputStream(),WasteType.class);
            WasteType finalWasteType = wasteDao.save(newWasteType);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            out.println(mapperRetour.writeValueAsString(finalWasteType));


        }catch(Exception e){
            System.out.println("erreur dans le doPOst");
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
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
            WasteType actualWasteType = mapper.readValue(req.getInputStream(),WasteType.class);
            WasteType existingWasteType = wasteDao.findById(id);
            if(existingWasteType == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            actualWasteType.setId(id);     
            wasteDao.modify(actualWasteType);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualWasteType));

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

        if(splits.length != 2){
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

        try{
            wasteDao.delete(id);
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);

        }catch(SQLException e){
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_CONFLICT);

        }catch(IdNotExistsException e){
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
}
