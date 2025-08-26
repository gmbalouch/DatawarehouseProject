
package entities;

public class Medication {
    private int medicationId;
    private int patientId;
    private String medicationName;
    private String dosage;

    // Constructor
    public Medication(int medicationId, int patientId, String medicationName, String dosage) {
        this.medicationId = medicationId;
        this.patientId = patientId;
        this.medicationName = medicationName;
        this.dosage = dosage;
    }

    // Getters and Setters
    public int getMedicationId() { return medicationId; }
    public void setMedicationId(int medicationId) { this.medicationId = medicationId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getMedicationName() { return medicationName; }
    public void setMedicationName(String medicationName) { this.medicationName = medicationName; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }
}
