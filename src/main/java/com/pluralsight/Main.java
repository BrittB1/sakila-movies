package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.*;
import  java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BasicDataSource ds = new BasicDataSource();
        ds.setUrl("jdbc:mysql://localhost:3306/sakila");
        ds.setUsername("root");
        ds.setPassword("yearup");

        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome - Enter an Actor's last name to start your search: ");
        String lastName = keyboard.nextLine();


        try (Connection cn = ds.getConnection()) {

            String query = "SELECT first_name, last_name FROM actor WHERE last_name = ?";
            PreparedStatement ps = cn.prepareStatement(query);
           ps.setString(1,lastName);

           ResultSet rs = ps.executeQuery();

           boolean found = false;

           while(rs.next()) {
               found = true;
               String firstName = rs.getString("first_name");
               String actorLastName = rs.getString("last_Name");

               System.out.println(firstName + " " + actorLastName);
           }
           if(!found) {
               System.out.println("Sorry. No actors found with last name: " + lastName);
           }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
