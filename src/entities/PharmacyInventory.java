package entities;

public class PharmacyInventory {
    private int medicationId;
    private String medicationName;
    private int stockLevel;
    private String supplierName;
    private String category;

    // Constructor
    public PharmacyInventory(int medicationId, String medicationName, int stockLevel, String supplierName, String category) {
        this.medicationId = medicationId;
        this.medicationName = medicationName;
        this.stockLevel = stockLevel;
        this.supplierName = supplierName;
        this.category = category;
    }

    // Getters and Setters
    public int getMedicationId() { return medicationId; }
    public void setMedicationId(int medicationId) { this.medicationId = medicationId; }

    public String getMedicationName() { return medicationName; }
    public void setMedicationName(String medicationName) { this.medicationName = medicationName; }

    public int getStockLevel() { return stockLevel; }
    public void setStockLevel(int stockLevel) { this.stockLevel = stockLevel; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
