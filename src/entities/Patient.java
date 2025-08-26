
package entities;

import java.time.LocalDate;

public class Patient {
    private int patientId;
    private String name;
    private LocalDate birthday;
    private String gender;
    LocalDate validFrom;
    LocalDate validTo;
    
    
    // Constructor
    public Patient(int patientId, String name, LocalDate birthday, String gender, LocalDate validFrom, LocalDate validTo) {
        this.patientId = patientId;
        this.name = name;
        this.birthday = birthday;
        this.gender = gender;
        this.validFrom=validFrom;
        this.validTo=validTo;
    }

    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthday() { return birthday; }
    public void setBirthday(LocalDate birthday) { this.birthday = birthday; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }
    
}
    
    