/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectpractice.config;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Amruta
 */
public class DBConnection {
    public static Connection getConnection(){
        Connection con = null;
        try {
             Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/demo";
            String user = "root";
            String password = "ADMIN";

            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful...");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
   
}
