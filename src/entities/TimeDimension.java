package entities;

public class TimeDimension {
    private int timeId;
    private int year;
    private int month;
    private int day;
    private int quarter;

    // Constructor
    public TimeDimension(int timeId, int year, int month, int day, int quarter) {
        this.timeId = timeId;
        this.year = year;
        this.month = month;
        this.day = day;
        this.quarter = quarter;
    }

    // Getters and Setters
    public int getTimeId() { return timeId; }
    public void setTimeId(int timeId) { this.timeId = timeId; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getMonth() { return month; }
    public void setMonth(int month) { this.month = month; }

    public int getDay() { return day; }
    public void setDay(int day) { this.day = day; }

    public int getQuarter() { return quarter; }
    public void setQuarter(int quarter) { this.quarter = quarter; }
}
