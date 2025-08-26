package entities;

public class HospitalBilling {
    private int billId;
    private int visitId;
    private double procedureCost;
    private double medicationCost;
    private double insuranceClaim;
    private int dateKey;

    // Constructor
    public HospitalBilling(int billId, int visitId,int dateKey, double procedureCost, double medicationCost, double insuranceClaim) {
        this.billId = billId;
        this.visitId = visitId;
        this.procedureCost = procedureCost;
        this.medicationCost = medicationCost;
        this.insuranceClaim = insuranceClaim;
        this.dateKey=dateKey;
    }

    // Getters and Setters
    public int getBillId() { return billId; }
    public void setBillId(int billId) { this.billId = billId; }

    public int getVisitId() { return visitId; }
    public void setVisitId(int visitId) { this.visitId = visitId; }

    public double getProcedureCost() { return procedureCost; }
    public void setProcedureCost(double procedureCost) { this.procedureCost = procedureCost; }

    public double getMedicationCost() { return medicationCost; }
    public void setMedicationCost(double medicationCost) { this.medicationCost = medicationCost; }

    public double getInsuranceClaim() { return insuranceClaim; }
    public void setInsuranceClaim(double insuranceClaim) { this.insuranceClaim = insuranceClaim; }

    public int getDateKey() { return dateKey; }
    public void setDateKey(int dateKey) { this.dateKey = dateKey; }
}
