package controleur;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import dao.DepositDAO;
import dto.Deposit;
import dto.DepositElt;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.SecurityUtil;

@WebServlet("/deposits/*")
public class DepositRestAPI extends HttpServlet {

    private DepositDAO dao;

    public DepositRestAPI(){
        this.dao = new DepositDAO();
        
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
            resp.setStatus(HttpServletResponse.SC_OK);
            List<DepositElt> liste = dao.findAll();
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
            
        Deposit e = dao.findById(id);
        if(e == null){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }else{
            resp.setStatus(HttpServletResponse.SC_OK);
            out.print(objectMapper.writeValueAsString(e));
            
        }
        
        return;
    }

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
            Deposit depot = mapper.readValue(req.getInputStream(),Deposit.class);
            Deposit finaldepot = dao.save(depot);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            out.println(mapperRetour.writeValueAsString(finaldepot));


        }catch(SQLException | IllegalArgumentException e){
            System.out.println("erreur dans le doPOst");
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        }catch(IllegalStateException a){
            a.printStackTrace();
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);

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
            Deposit actualDeposit = mapper.readValue(req.getInputStream(),Deposit.class);
            Deposit existingDeposit = dao.findById(id);
            if(existingDeposit == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            actualDeposit.setId(id);     
            dao.modify(actualDeposit);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualDeposit));

        }catch(SQLException e){
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        
    }    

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
            Deposit actualDeposit = mapper.readValue(req.getInputStream(),Deposit.class);
            Deposit existingDeposit = dao.findById(id);
            if(existingDeposit == null){
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND); 
                return;
            }
            actualDeposit.setId(id);            
            actualDeposit.merge(existingDeposit);
            dao.modify(actualDeposit);
            resp.setStatus(HttpServletResponse.SC_OK);
            out.println(mapperRetour.writeValueAsString(actualDeposit));

        }catch(Exception e){
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        
    }
}
