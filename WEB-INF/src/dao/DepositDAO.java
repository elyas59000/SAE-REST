package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.Deposit;
import dto.DepositElt;

public class DepositDAO {

    private DS ds;

    public DepositDAO(){
        try {
            this.ds = new DS();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public Deposit findById(int id){
        Deposit depot;
        try(Connection con = ds.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from Deposit where id="+id);
            if(rs.next()){ 
                depot = new Deposit(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getDate(6),rs.getBoolean(7));
                return depot;
            }
                        
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<DepositElt> findAll(){
        List<DepositElt> liste = new ArrayList<DepositElt>();
        try(Connection con = ds.getConnection()){
            String requete = """
                    select  w.nom, c.adresse from Deposit AS d 
                JOIN 
                    WasteType as w ON d.wasteTypeId = w.id 
                JOIN 
                    CollectionPoint as c ON d.pointId = c.id    
                ORDER BY d.id asc                        
            """;
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                String nomDechets = rs.getString(1);
                String adresse = rs.getString(2);
                DepositElt depot = new DepositElt(nomDechets, adresse);
                liste.add(depot);     
            }
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        return liste;
    }

    public Deposit save(Deposit depot) throws SQLException{
        if(depot.getPoids()<0) throw new IllegalArgumentException();
        try(Connection con = ds.getConnection()){ 
            String dechetAccepte = """
                    SELECT COUNT(*) FROM accepts
                    WHERE pointid = ? AND wastetypeid = ?
                    """;
            PreparedStatement psCheck = con.prepareStatement(dechetAccepte);
            psCheck.setInt(1,depot.getPointId());
            psCheck.setInt(2, depot.getWasteTypeId());
            ResultSet rsCheck = psCheck.executeQuery();
            rsCheck.next();
            if(rsCheck.getInt(1)==0) throw new IllegalArgumentException();

            String requete = """
                INSERT INTO Deposit (userId, pointId, wasteTypeId, poids, datedepot, collecte)
                SELECT ?, ?, ?, ?, ?, ?     
                FROM 
                    CollectionPoint c
                WHERE 
                    c.id = ?
                AND 
                    (SELECT COALESCE(SUM(d.poids), 0) FROM Deposit d 
                WHERE 
                    d.pointId = ?) + ? <= c.capaciteMax
                """;
            //RETURN_GENERATED_KEYS -> retourne la clé primaire généré, donc l'id généré
            PreparedStatement ps = con.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);  
            ps.setInt(1, depot.getUserId()); 
            ps.setInt(2, depot.getPointId());
            ps.setInt(3, depot.getWasteTypeId());
            ps.setInt(4, depot.getPoids());
            ps.setDate(5, depot.getDatedepot());
            ps.setBoolean(6, depot.isCollecte());
            ps.setInt(7, depot.getPointId());  
            ps.setInt(8, depot.getPointId());  
            ps.setInt(9, depot.getPoids()); 
            int row = ps.executeUpdate();
            if(row == 0) throw new IllegalStateException();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                depot.setId(rs.getInt(1));
            }
            return depot;
        
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
            return null;
        }

    }

    public void modify(Deposit depot) throws SQLException{
        try(Connection con = ds.getConnection()){
            String requete = "Update  deposit SET userId = ?, pointId = ?, wasteTypeId = ?, poids = ?, datedepot = ?, collecte = ? where id = ? ";
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setInt(1, depot.getUserId());
            ps.setInt(2, depot.getPointId());
            ps.setInt(3, depot.getWasteTypeId());
            ps.setInt(4, depot.getPoids());
            ps.setDate(5, depot.getDatedepot());
            ps.setBoolean(6, depot.isCollecte());
            ps.setInt(7, depot.getId());            
            ps.executeUpdate();
          
        }
    }
    


    
}
