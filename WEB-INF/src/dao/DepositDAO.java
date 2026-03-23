package dao;

import java.sql.Connection;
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
                depot = new Deposit(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getString(6),rs.getBoolean(7));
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
                    JOIN WasteType as w ON d.wasteTypeId = w.id 
                    JOIN CollectionPoint as c ON d.pointId = c.id    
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


    
}
