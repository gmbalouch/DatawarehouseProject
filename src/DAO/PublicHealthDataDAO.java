
package DAO;

import db.DBConnection;
import entities.PublicHealthData;
import java.sql.*;
import javax.swing.table.DefaultTableModel;


public class PublicHealthDataDAO {
    public void addHealthData(PublicHealthData publicHealthData) throws SQLException {
        String query = "INSERT INTO dim_public_health_stats(stats_id, report_month, zip_code, flu_cases, date_key) VALUES (?, ?, ?, ?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, publicHealthData.getStatId());
            stmt.setDate(2, (Date) publicHealthData.getMonth());
            stmt.setInt(3, publicHealthData.getZipCode());
            stmt.setInt(4, publicHealthData.getFluCases());
            stmt.setInt(5, publicHealthData.getDateKey());
            
            System.out.println(publicHealthData.getStatId()+" "+ publicHealthData.getMonth()+" "
            + publicHealthData.getZipCode()+" "+ publicHealthData.getFluCases()+" "+ publicHealthData.getDateKey());
            stmt.executeUpdate();
        
            }
            
    }
    
    public DefaultTableModel fetchPublicHealthData() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"STATS ID", "REPORT MONTH", "ZIP CODE", "FLU CASES","DATE KEY"}, 0);
        try (Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM public.dim_public_health_stats")) {

        while (rs.next()) {
            
            model.addRow(new Object[]{rs.getInt("stats_id"), rs.getDate("report_month").getMonth(), rs.getInt("zip_code"),
                rs.getInt("flu_cases"), rs.getInt("date_key")});
        }
        
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        return model;
    }
    
}
