/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import db.DBConnection;
import entities.PharmacyInventory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author hp
 */
public class PharmacyInventoryDAO {
    public void insertMedications(PharmacyInventory pharmacyInventory) throws SQLException {
       String query = "INSERT INTO public.dim_medication(medication_id, name, supplier_name, category, stock_level) VALUES (?, ?, ?, ?, ?);";
        try (Connection conn = DBConnection.getConnection();
             
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, pharmacyInventory.getMedicationId());
            stmt.setString(2, pharmacyInventory.getMedicationName());
            stmt.setString(3, pharmacyInventory.getSupplierName());
            stmt.setString(4, pharmacyInventory.getCategory());
            stmt.setInt(5, pharmacyInventory.getStockLevel());
             
            
            System.out.println("Inventory");  
            System.out.println(pharmacyInventory.getMedicationId()+" "+pharmacyInventory.getMedicationName()+" "+pharmacyInventory.getSupplierName()+" "+ pharmacyInventory.getCategory()+" "+pharmacyInventory.getStockLevel());
            
            stmt.executeUpdate();
        }
     }
    
    public DefaultTableModel fetchPharmacyData() {
        
        DefaultTableModel model = new DefaultTableModel(new String[]{"MEDICATION ID", "NAME", "SUPPLIER NAME", "CATEGORY", "STOCK LEVEL"}, 0);
        try (Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM public.dim_medication")) {

            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("medication_id"), rs.getString("name"),
                    rs.getString("supplier_name"), rs.getString("category"), rs.getInt("stock_level")});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return model;
    }
}


