package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import dao.WasteDAO;
import dto.WasteType;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/waste-types/*")
public class WasteTypeRestAPI extends HttpServlet {
    
    private WasteDAO wasteDao;
    private List<WasteType> liste;

    public WasteTypeRestAPI(){
        this.wasteDao = new WasteDAO();
        
    }

    
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        ObjectMapper objectMapper = new ObjectMapper();

        String info = req.getPathInfo();
        System.out.println("  PathInfo: " + info);

        if(info == null || info.equals("/")){
            this.liste = wasteDao.findAll();
            String jsonString = objectMapper.writeValueAsString(liste);
            out.print(jsonString);
            return;
        }

        String[] splits = info.split("/");
        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        int id = Integer.parseInt(splits[1]);
        
        WasteType e = wasteDao.findById(id);
        out.print(objectMapper.writeValueAsString(e));
        return;
    }

    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ObjectMapper mapper = new ObjectMapper();
        PrintWriter out = resp.getWriter();

        try{
            WasteType newWasteType = mapper.readValue(req.getInputStream(),WasteType.class);
            WasteType existingWasteType = wasteDao.findById(newWasteType.getId());
            if(existingWasteType != null){
                resp.setStatus(HttpServletResponse.SC_CONFLICT);
                return;
            }
            WasteType finalWasteType = wasteDao.save(newWasteType);
            out.println(mapper.writeValueAsString(finalWasteType));


        }catch(Exception e){
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String info = req.getPathInfo();

        String[] splits = info.split("/");

        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        int id = Integer.parseInt(splits[1]);

        ObjectMapper mapper = new ObjectMapper();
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
            out.println(mapper.writeValueAsString(actualWasteType));
            resp.setStatus(HttpServletResponse.SC_OK);


        }catch(Exception e){
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String info = req.getPathInfo();

        String[] splits = info.split("/");

        if(splits.length != 2){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        int id = Integer.parseInt(splits[1]);
        try{
            wasteDao.delete(id);
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);

        }catch(Exception e){
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        }

        
    }
    
}
