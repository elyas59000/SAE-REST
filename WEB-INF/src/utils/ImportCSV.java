package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Date;
import java.sql.SQLException;

import dao.DepositDAO;
import dto.Deposit;

public class ImportCSV {

    public static void main(String[] args) {
        String fichierCSV = "depots.csv";
        InputStream is = ImportCSV.class.getResourceAsStream(fichierCSV);
        if (is == null) {
            System.out.println("fichier non trouvé");
            return; 
        }         
        String separateur = ","; 
        DepositDAO dao = new DepositDAO();


        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            
            String ligne;
            br.readLine(); 

            while ((ligne = br.readLine()) != null) {
                
                String[] colonnes = ligne.split(separateur);

                try {
                    
                    int userId = Integer.parseInt(colonnes[0].trim());
                    int pointId = Integer.parseInt(colonnes[1].trim());
                    int wasteTypeId = Integer.parseInt(colonnes[2].trim());
                    int poids = Integer.parseInt(colonnes[3].trim());
                    Date dateDepot = Date.valueOf(colonnes[4].trim());                     
                    Boolean collecte = Boolean.parseBoolean(colonnes[5].trim());
                    Deposit depot = new Deposit(0, userId, pointId, wasteTypeId, poids, dateDepot, collecte);
                    dao.save(depot); 
                    
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                    System.err.println("Erreur de format sur cette ligne : " + ligne);
                } catch (SQLException e) {
                    e.printStackTrace();
                    System.err.println("Erreur SQL sur cette ligne : " + ligne);
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}