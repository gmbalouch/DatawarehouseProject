/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author hp
 */
import db.DBConnection;
import java.sql.*;
import java.util.*;

public class ReportDAO {
    
   /*
    public List<String> getAverageCostByAgeAndGender() throws SQLException {
        List<String> result = new ArrayList<>();
        String query = "SELECT p.age, p.gender, AVG(h.procedure_cost + h.medication_cost) AS average_total_cost " +
                       "FROM patient p " +
                       "JOIN hospital_billing h ON p.patient_id = h.patient_id " +
                       "GROUP BY p.age, p.gender " +
                       "ORDER BY p.age, p.gender";

        try ( Connection conn = DBConnection.getConnection();
                
        PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery()){
            while (rs.next()) {
                int age = rs.getInt("age");
                String gender = rs.getString("gender");
                double avgCost = rs.getDouble("average_total_cost");
                result.add("Age: " + age + ", Gender: " + gender + ", Avg Cost: $" + avgCost);
            }
        }
        return result;
    }

    
    public List<String> getTopDiagnoses() throws SQLException {
        List<String> result = new ArrayList<>();
        String query = "SELECT diagnosis, COUNT(*) AS diagnosis_count " +
                       "FROM diagnoses " +
                       "GROUP BY diagnosis " +
                       "ORDER BY diagnosis_count DESC " +
                       "LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String diagnosis = rs.getString("diagnosis");
                int count = rs.getInt("diagnosis_count");
                result.add("Diagnosis: " + diagnosis + ", Count: " + count);
            }
        }
        return result;
    }

    public List<String> getMostUsedMedications() throws SQLException {
        List<String> result = new ArrayList<>();
        String query = "SELECT medication_name, COUNT(*) AS usage_count " +
                       "FROM medication " +
                       "GROUP BY medication_name " +
                       "ORDER BY usage_count DESC " +
                       "LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String medicationName = rs.getString("medication_name");
                int count = rs.getInt("usage_count");
                result.add("Medication: " + medicationName + ", Count: " + count);
            }
        }
        return result;
    }
    */
    
    public List<String> getAverageCostByAgeAndGender() throws SQLException {
    List<String> result = new ArrayList<>();
    String query = "SELECT \n" +
                   "    CASE \n" +
                   "        WHEN age_at_visit < 18 THEN 'Under 18'\n" +
                   "        WHEN age_at_visit BETWEEN 18 AND 35 THEN '18-35'\n" +
                   "        WHEN age_at_visit BETWEEN 36 AND 60 THEN '36-60'\n" +
                   "        ELSE '60+'\n" +
                   "    END AS age_group,\n" +
                   "    gender_at_visit,\n" +
                   "    AVG(b.procedure_cost + b.medication_cost) AS avg_treatment_cost\n" +
                   "FROM fact_patient_visit pv\n" +
                   "JOIN fact_billing b ON pv.visit_id = b.visit_id\n" +
                   "GROUP BY age_group, gender_at_visit\n" +
                   "ORDER BY age_group, gender_at_visit";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            String ageGroup = rs.getString("age_group");
            String gender = rs.getString("gender_at_visit");
            double avgCost = rs.getDouble("avg_treatment_cost");
            result.add("Age Group: " + ageGroup + ", Gender: " + gender + ", Avg Cost: $" + avgCost);
        }
    }
    return result;
}

public List<String> getTopDiagnoses() throws SQLException {
    List<String> result = new ArrayList<>();
    String query = "SELECT d.description AS diagnosis, COUNT(*) AS diagnosis_count\n" +
                   "FROM fact_patient_visit pv\n" +
                   "JOIN dim_diagnosis d ON pv.diagnosis_id = d.diagnosis_id\n" +
                   "GROUP BY d.description\n" +
                   "ORDER BY diagnosis_count DESC\n" +
                   "LIMIT 10";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            String diagnosis = rs.getString("diagnosis");
            int count = rs.getInt("diagnosis_count");
            result.add("Diagnosis: " + diagnosis + ", Count: " + count);
        }
    }
    return result;
}

public List<String> getMostUsedMedications() throws SQLException {
    List<String> result = new ArrayList<>();
    String query = "SELECT name AS medication_name, stock_level\n" +
                   "FROM dim_medication\n" +
                   "ORDER BY stock_level ASC\n" +
                   "LIMIT 10"; // Assuming low stock implies high usage

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            String medicationName = rs.getString("medication_name");
            int stock = rs.getInt("stock_level");
            result.add("Medication: " + medicationName + ", Estimated Usage (low stock): " + stock);
        }
    }
    return result;
    }

}
