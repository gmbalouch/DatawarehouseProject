/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import db.DBConnection;
import entities.HospitalBilling;
import entities.Patient;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author hp
 */
public class HospitalBillingDAO {
    public void addBilling(HospitalBilling hospitalbilling) throws SQLException {
       String query = "INSERT INTO fact_billing (billing_id, visit_id, procedure_cost, medication_cost, insurance_claim, billing_date_key) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, hospitalbilling.getBillId());
            stmt.setInt(2, hospitalbilling.getVisitId());
            stmt.setDouble(3, hospitalbilling.getProcedureCost());
            stmt.setDouble(4, hospitalbilling.getMedicationCost());
            stmt.setDouble(5, hospitalbilling.getInsuranceClaim());
             stmt.setInt(6, hospitalbilling.getDateKey());
            
            System.out.println("Billing Hospital");  
            System.out.println( hospitalbilling.getBillId()+" "+  hospitalbilling.getVisitId()+" "+hospitalbilling.getProcedureCost()+" "
                    + ""+ hospitalbilling.getMedicationCost()+" "+ hospitalbilling.getInsuranceClaim()+" "+ hospitalbilling.getDateKey());
            
            stmt.executeUpdate();
        }
     }
    
    public DefaultTableModel fetchBillingData() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"BILLING ID", "VISIT ID", "PROCEDURE COST", "MEDIACTION COST","INSURANCE CLAIM", "BILLING DATE KEY"}, 0);
        try (Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM FACT_BILLING")) {

        while (rs.next()) {
            model.addRow(new Object[]{rs.getInt("billing_id"), rs.getInt("visit_id"), rs.getDouble("procedure_cost"),
                rs.getDouble("medication_cost"), rs.getDouble("insurance_claim"),rs.getInt("billing_date_key") });
        }
        
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        return model;
    }
}


