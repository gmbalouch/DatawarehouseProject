/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import db.DBConnection;
import entities.Patient;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class PatientDAO {
    public void addPatient(Patient patient) throws SQLException {
       String query = "INSERT INTO dim_patient (patient_id, name, date_of_birth, gender, valid_from, valid_to) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, patient.getPatientId());
            stmt.setString(2, patient.getName());
            stmt.setDate(3,Date.valueOf(patient.getBirthday()));
            stmt.setString(4, patient.getGender());
            stmt.setDate(5,Date.valueOf(patient.getValidFrom()));
            stmt.setDate(6,Date.valueOf(patient.getValidTo()));
            
            System.out.println("DatabaseConnected");  
            System.out.println("Inserting: ID=" + patient.getPatientId()
                   + ", Name=" + patient.getName()
                   + ", Birthday=" + patient.getBirthday()
                   + ", Gender=" + patient.getGender()
                   +", From = "+ patient.getValidFrom()
                   +", To = "+ patient.getValidTo());
            stmt.executeUpdate();
        }
    }

    public DefaultTableModel fetchPatientData() {
        
        DefaultTableModel model = new DefaultTableModel(new String[]{"PATIENT ID", "NAME", "GENDER", "DATE OF BIRTH", "VALID FROM", "VALID TO"}, 0);
        try (Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM public.dim_patient")) {

            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("patient_id"), rs.getString("name"), rs.getString("gender"), rs.getDate("date_of_birth"), rs.getDate("valid_from"),rs.getDate("valid_to")});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return model;
    }

    
  /*  public List<Patient> getAllPatients() throws SQLException {
        List<Patient> patients = new ArrayList<>();
        String query = "SELECT * FROM patients";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                patients.add(new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender")
                ));
            }
        }
        return patients;
    }*/

}
