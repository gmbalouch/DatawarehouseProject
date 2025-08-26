/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;


import java.util.Date;

import java.util.Date;

public class PublicHealthData {

    private int statId;
    private Date month;
    private int zipCode;
    private int fluCases;
    private int dateKey;

    // Constructors
    public PublicHealthData() {
    }

    public PublicHealthData(int statId, Date month, int zipCode, int fluCases, int dateKey) {
        this.statId = statId;
        this.month = month;
        this.zipCode = zipCode;
        this.fluCases = fluCases;
        this.dateKey = dateKey;
    }
    public PublicHealthData( Date month, int zipCode, int fluCases, int dateKey) {
   
        this.month = month;
        this.zipCode = zipCode;
        this.fluCases = fluCases;
        this.dateKey = dateKey;
    }

    // Getters and Setters
    public int getStatId() {
        return statId;
    }

    public void setStatId(int statId) {
        this.statId = statId;
    }

    public Date getMonth() {
        return month;
    }

    public void setMonth(Date month) {
        this.month = month;
    }

    public int getZipCode() {
        return zipCode;
    }

    public void setZipCode(int zipCode) {
        this.zipCode = zipCode;
    }

    public int getFluCases() {
        return fluCases;
    }

    public void setFluCases(int fluCases) {
        this.fluCases = fluCases;
    }

    public int getDateKey() {
        return dateKey;
    }

    public void setDateKey(int dateKey) {
        this.dateKey = dateKey;
    }

    @Override
    public String toString() {
        return "PublicHealthData{" +
                "statId=" + statId +
                ", month=" + month +
                ", zipCode=" + zipCode +
                ", fluCases=" + fluCases +
                ", dateKey=" + dateKey +
                '}';
    }
}

