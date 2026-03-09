package dao;


import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class DS {
    private String driver;
    private String url;
    private String login;
    private String password;
    private String configFile = "/home/infoetu/elyas.rabhiu.etu/coursweb/config/config.postgres.prop";

    // Constructeur qui charge le fichier de propriétés
    public DS() throws IOException, ClassNotFoundException {
        Properties p = new Properties();
        p.load(new FileInputStream(configFile));

        this.driver = p.getProperty("driver");
        this.url = p.getProperty("url");
        this.login = p.getProperty("login");
        this.password = p.getProperty("password");

        // Charger le driver JDBC
        Class.forName(driver);
    }

    // Méthode pour obtenir une nouvelle connexion
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, login, password);
    }
}
