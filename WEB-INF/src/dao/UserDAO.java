package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.User;

public class UserDAO {

    private DS ds;

    public UserDAO(){
        try {
            this.ds = new DS();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public List<User> leaderboard(){
         List<User> liste = new ArrayList<User>();
        try(Connection con = ds.getConnection()){
            String requete = """
                SELECT u.id,u.login,SUM(d.poids * w.pointsPerKilo) AS score
            FROM  
                users AS u  
            JOIN 
                Deposit AS d on u.id = d.userId 
            JOIN 
                WasteType AS w on w.id = d.wasteTypeId 
            GROUP BY u.id 
            ORDER BY score DESC 
            LIMIT 10;
                      
            """;
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                int id = rs.getInt(1);
                String login = rs.getString(2);
                int score = rs.getInt(3);
                User user = new User(id, login, score);
                liste.add(user);     
            }
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        return liste;

        
    }
    
}
