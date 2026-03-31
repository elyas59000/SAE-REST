package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import dto.User;
import dto.UserScore;

public class UserDAO {

    private DS ds;

    public UserDAO(){
        try {
            this.ds = new DS();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public User findById(int id){
        User user;
        try(Connection con = ds.getConnection()){
            
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from users where id="+id);
            if(rs.next()){ 
                user = new User(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4));
                return user;
            }
                        
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<UserScore> leaderboard(){
         List<UserScore> liste = new ArrayList<UserScore>();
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
                UserScore user = new UserScore(id, login, score);
                liste.add(user);     
            }
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        return liste;
    }

    public void modify(User user){
        try(Connection con = ds.getConnection()){
            String requete = "Update  users SET login = ?, password = ?, role = ? where id = ? ";
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setString(1, user.getLogin());
            ps.setString(2,user.getPassword());
            ps.setString(3, user.getRole());
            ps.setInt(4, user.getId());
            ps.executeUpdate();
          
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

    }

    public User findByLoginAndPassword(String login, String password){
        User user;
        try(Connection con = ds.getConnection()){
            String requete = "Select id,role from  users where login = ? and password = ? limit 1";
            PreparedStatement ps = con.prepareStatement(requete);
            ps.setString(1, login);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                user = new User(rs.getInt(1), login, password, rs.getString(2));
                return user;

            }          
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;


    }


    
}
