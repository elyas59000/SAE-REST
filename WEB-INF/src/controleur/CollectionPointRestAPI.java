package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import dao.CollectionPointDAO;
import dto.Point;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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

        if(info == null || info.equals("/")){
            List<Point> liste = dao.findAll();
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
            
        Point e = dao.findById(id);
        if(e == null){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }else{
            out.print(objectMapper.writeValueAsString(e));
            
        }
        
        return;
        
    }
    
}
 