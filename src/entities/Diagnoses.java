package entities;

public class Diagnoses {
    private int diagnosisId;
    private int patientId;
    private String diagnosis;
    private String date;

    // Constructor
    public Diagnoses(int diagnosisId, int patientId, String diagnosis, String date) {
        this.diagnosisId = diagnosisId;
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.date = date;
    }

    // Getters and Setters
    public int getDiagnosisId() { return diagnosisId; }
    public void setDiagnosisId(int diagnosisId) { this.diagnosisId = diagnosisId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}

