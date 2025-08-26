
package ETL;


import DAO.HospitalBillingDAO;
import DAO.PatientDAO;
import DAO.PharmacyInventoryDAO;
import DAO.PublicHealthDataDAO;
import entities.Patient;
import java.io.*;
import java.sql.*;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import entities.HospitalBilling;
import entities.PharmacyInventory;
import entities.PublicHealthData;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ETLProcess {
    // For Integers
    private int safeParseInt(String value) {
        return (value == null || value.trim().isEmpty()) ? 0 : Integer.parseInt(value.trim());
    }

// For Doubles
    private double safeParseDouble(String value) {
        return (value == null || value.trim().isEmpty()) ? 0.0 : Double.parseDouble(value.trim());
    }

// For Strings (returns null if empty)  
    private String safeParseString(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }

    
    public void parseCSV(String filePath, String type) throws CsvValidationException, SQLException, ParseException {
    try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
        System.out.println(filePath +"\n"+ type);
        String[] line;
        boolean skipHeader=true;
        PatientDAO patientDAO = new PatientDAO();
        HospitalBillingDAO hospitalBillingDAO=new HospitalBillingDAO();
       
        PharmacyInventoryDAO pharmacyInventoryDAO=new PharmacyInventoryDAO();
        PublicHealthDataDAO publicHealthDataDAO=new PublicHealthDataDAO();
        
        while ((line = reader.readNext()) != null) {
            
            if (skipHeader) {
                skipHeader = false; // skip the header row
                continue;
            }
            // process each line based on the type (e.g., patient, diagnosis, medication)
            if ("patient".equals(type)) {
               ///                              patient_id           name                 age                      gender      visit_id        visit_date
                LocalDate today = LocalDate.now();
                LocalDate birthday = today.minusYears(Integer.parseInt(line[2]));
                    
                String visitDateStr = line[5].trim(); // remove spaces just in case
                LocalDate validFrom = null;
                LocalDate validTo=null;    
                
                DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("M/d/yyyy");
                DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                try {
                     validFrom = LocalDate.parse(visitDateStr, formatter1);
                } catch (DateTimeParseException e1) {
                try {
                        validFrom = LocalDate.parse(visitDateStr, formatter2);
                } catch (DateTimeParseException e2) {
                    System.out.println("Failed to parse date: " + visitDateStr);
                    e2.printStackTrace();
                }
            }

            if (validFrom != null) {
                validTo = validFrom.plusMonths(6);
                System.out.println("Visit Date: " + validFrom + ", Valid To: " + validTo);
            } 
                 


//                                              fd pat_id          name          birthday       gender   vilif_From   valid to
            //System.out.println(Integer.parseInt(line[0]) +" "+ line[1] +" "+ birthday+" "+ line[3]+" "+validFrom+""+validTo);  
            Patient patient = new Patient(Integer.parseInt(line[0]) , line[1] ,birthday, line[3],validFrom,validTo);
               
            patientDAO.addPatient(patient);
            
        }else if ("hospitalBilling".equals(type)) {
            //System.out.println(safeParseInt(line[0])+""+ safeParseInt(line[1])+""+ line[5]+""+ safeParseDouble(line[2])+""+safeParseDouble(line[3])+""+safeParseDouble(line[4]));
                              //billId, visitId,int dateKey, double procedureCost, double medicationCost, double insuranceClaim
            HospitalBilling HospitalBilling= new HospitalBilling
            (safeParseInt(line[0]), safeParseInt(line[1]), safeParseInt(line[5]), safeParseDouble(line[2]),safeParseDouble(line[3]),safeParseDouble(line[4])) ;
            
            //HospitalBilling HospitalBilling= new HospitalBilling(1, 1, 20240101, 223.33,44.34,55.35) ;
            hospitalBillingDAO.addBilling(HospitalBilling);
            
           
        }else if ("pharmacyInventory".equals(type)) {
            // PharmacyInventory(int medicationId, String medicationName, int stockLevel, String supplierName, String category) 
            PharmacyInventory pharmacyInventory=new PharmacyInventory(safeParseInt(line[0]),safeParseString(line[1]) , safeParseInt(line[2]), safeParseString(line[3]),safeParseString(line[4])); 
            //PharmacyInventory pharmacyInventory=new PharmacyInventory(1,"penadol" , 4, "gm","abc");
            pharmacyInventoryDAO.insertMedications(pharmacyInventory);
           
            
        } else if ("publicHealthInventory".equals(type)) {
            
            //                                                        month                             zipcode            flucases            datekey
           String rawMonth = line[1];                 // "2024-01"
           java.sql.Date monthDate = Date.valueOf(rawMonth + "-01");
           PublicHealthData publicHealthData=new PublicHealthData(safeParseInt(line[0]),monthDate ,safeParseInt(line[2]), safeParseInt(line[3]), safeParseInt(line[4]));
            
           
            publicHealthDataDAO.addHealthData(publicHealthData);
            
        }
    }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}