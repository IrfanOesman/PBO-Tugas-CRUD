/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Irfan Oesman Asa
 */
public class Koneksi {
    
    
    private static Connection koneksi;
    
    public static Connection configDB() {
    try {
        String url = "jdbc:mysql://localhost:3306/mahasiswa";
        String user = "root";
        String pass = "";

        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

        koneksi = DriverManager.getConnection(url, user, pass);

    } catch (SQLException e) {
        System.out.println("Koneksi Gagal : " + e.getMessage());
    }

    return koneksi;
    }   
}

