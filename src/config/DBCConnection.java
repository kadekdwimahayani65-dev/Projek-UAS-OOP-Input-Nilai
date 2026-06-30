/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Ayudwi
 */
public class DBCConnection {
     private static Connection conn;
    
    public static Connection getConnection(){
        if(conn == null){
            try {
              String url = "jdbc:mysql://localhost:3306/db_kampus";
              String user = "root";
              String password = "kdaydwmaha20";
              
              conn = DriverManager.getConnection(url, user, password);
              
            } catch (Exception e) {
              System.out.println("Gagal terhubung ke database");
              e.printStackTrace();
            }
        
            }
            return conn;
        }
}
