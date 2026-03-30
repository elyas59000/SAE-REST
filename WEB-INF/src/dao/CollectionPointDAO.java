package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.Point;
import dto.PointStatus;
import dto.WasteType;


public class CollectionPointDAO {

    private DS ds;
    private WasteDAO wasteDAO;

    public CollectionPointDAO(){
        try {
            this.ds = new DS();
        } catch (Exception e) {
            e.printStackTrace();
        }
        wasteDAO = new WasteDAO();
        
    }

    public Point findById(int id){
        Point point;
        try(Connection con = ds.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from CollectionPoint where id="+id);
            if(rs.next()){
                point = new Point(rs.getInt(1), rs.getString(2), rs.getInt(3),acceptedTypes(id));
                return point;
            }
                        
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<Point> findAll(){
        List<Point> liste = new ArrayList<Point>();
        try(Connection con = ds.getConnection()){
            String requete = "select * from CollectionPoint ORDER BY id asc";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                int id = rs.getInt(1);
                String adresse = rs.getString(2);
                int capaciteMax = rs.getInt(3);
                Point point = new Point(id, adresse, capaciteMax);
                liste.add(point);     
            }
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        return liste;
    }

    public List<Point> findAllOverloaded(){
        List<Point> liste = new ArrayList<Point>();
        try(Connection con = ds.getConnection()){
            String requete = """
                SELECT c.id, c.adresse,c.capaciteMax,SUM(d.poids) AS total_poids
            FROM 
                collectionpoint AS c 
            JOIN 
                deposit AS d ON c.id = d.pointId 
            GROUP BY 
                c.id, 
                c.capaciteMax
            HAVING 
                SUM(d.poids) >= c.capaciteMax * 0.8 
            ORDER BY 
                c.id ASC;
            """;
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                int id = rs.getInt(1);
                String adresse = rs.getString(2);
                int capaciteMax = rs.getInt(3);
                Point point = new Point(id, adresse, capaciteMax);
                liste.add(point);     
            }
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        return liste;
    }

    public PointStatus findStatusById(int id){
        PointStatus point;
        try(Connection con = ds.getConnection()){
            String requete = """
                SELECT c.id, c.adresse,
                    COALESCE(SUM(d.poids), 0) * 100.0 / c.capaciteMax AS remplissage
                FROM 
                    CollectionPoint c
                LEFT JOIN 
                        Deposit d ON d.pointId = c.id AND d.collecte = false
                WHERE 
                    c.id = ?
                GROUP BY c.id, c.adresse, c.capaciteMax 
                    """;
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setInt(1, id);
    
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int idPoint = rs.getInt(1);
                String adresse = rs.getString(2);
                double remplissage = rs.getDouble(3);
                point = new PointStatus(idPoint,adresse,remplissage,remplissage > 100.0);
                return point;
            }
                        
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;

    }

    public List<WasteType> acceptedTypes(int pointId){
        List<WasteType> liste = new ArrayList<>();
        try(Connection con = ds.getConnection()){
            String requete = "select wastetypeid from accepts where pointid = ?";
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setInt(1, pointId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt(1);
                WasteType waste = wasteDAO.findById(id);
                liste.add(waste);     
            }
            return liste;
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
            return liste;
        }
        

    }

    public void modify(Point point){
        try(Connection con = ds.getConnection()){
            String requete = "Update  CollectionPoint SET adresse = ?, capaciteMax = ?  where id = ? ";
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setString(1, point.getAdresse());
            ps.setInt(2, point.getCapaciteMax());
            ps.setInt(3, point.getId());
            ps.executeUpdate();
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

    }

    public void delete(int id){
        try(Connection con = ds.getConnection()){
            String requete = """
            UPDATE deposit set collecte = true where id = ?  
            """;
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setInt(1, id);
            ps.executeUpdate();
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

    }
    
}
