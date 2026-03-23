package dao;

import java.net.IDN;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.WasteType;

public class WasteDAO {
    private DS ds;


    public WasteDAO(){
        try {
            this.ds = new DS();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public WasteType findById(int id){
        WasteType wastetype;
        try(Connection con = ds.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from WasteType where id="+id);
            if(rs.next()){
                wastetype = new WasteType(rs.getInt(1), rs.getString(2), rs.getInt(3));
                return wastetype;
            }

            con.close();
                        
        
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public WasteType save(WasteType wasteType){
        try(Connection con = ds.getConnection()){
            String requete = "INSERT INTO WasteType (nom, pointsPerKilo) VALUES (?, ?)";
            //RETURN_GENERATED_KEYS -> retourne la clé primaire généré, donc l'id généré
            PreparedStatement ps = con.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);  
            ps.setString(1, wasteType.getNom()); 
            ps.setInt(2, wasteType.getPointsPerKilo());            
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                wasteType.setId(rs.getInt("id"));
            }
            return wasteType;
        
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
            return null;
        }

    }

    public List<WasteType> findAll(){
        List<WasteType> liste = new ArrayList<WasteType>();
        try(Connection con = ds.getConnection()){
            String requete = "select * from WasteType ORDER BY id asc";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                int id = rs.getInt(1);
                String nom = rs.getString(2);
                int pointsPerKilo = rs.getInt(3);
                WasteType waste = new WasteType(id, nom, pointsPerKilo);
                liste.add(waste);     
            }
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        return liste;
    }

    public void delete(int id)throws IdNotExistsException,SQLException{
        try(Connection con = ds.getConnection()){
            String requete = "delete from WasteType where id="+id;
            Statement stmt = con.createStatement();
            int row = stmt.executeUpdate(requete);
            if(row == 0) throw new IdNotExistsException();

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void modify(WasteType wasteType){
        try(Connection con = ds.getConnection()){
            String requete = "Update  WasteType SET nom = ?, pointsPerKilo = ?  where id = ? ";
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setString(1, wasteType.getNom());
            ps.setInt(2, wasteType.getPointsPerKilo());
            ps.setInt(3, wasteType.getId());
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

    }
}

