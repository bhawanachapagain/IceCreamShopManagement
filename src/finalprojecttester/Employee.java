package finalprojecttester;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee working at the ice cream shop
 */
public class Employee {
    // Employee details
    private String employeeID;  // Unique ID for each employee
    private String name;        // Employee's full name
    private String position;    // Job role (e.g., "Manager", "Cashier")
    private double hourlyRate;  // How much they earn per hour
    private List<Shift> shifts; // List of all shifts worked

    /**
     * Creates a new employee
     * @param employeeID unique identifier
     * @param name full name
     * @param position job title
     * @param hourlyRate pay per hour
     */
    public Employee(String employeeID, String name, String position, double hourlyRate) {
        this.employeeID = employeeID;
        this.name = name;
        this.position = position;
        this.hourlyRate = hourlyRate;
        this.shifts = new ArrayList<>(); // Initialize empty shift list
    }

    /**
     * Calculates total hours worked in a week
     * @return total weekly hours
     */
    public int calculateWeeklyHours() {
        int totalHours = 0;
        for (Shift shift : shifts) {
            totalHours += shift.getDuration();
        }
        return totalHours;
    }

    /**
     * Calculates weekly pay based on hours worked
     * @return total pay for the week
     */
    public double calculateWeeklyPay() {
        return calculateWeeklyHours() * hourlyRate;
    }

    /**
     * Adds a new work shift to this employee
     * @param shift the shift to add
     */
    public void addShift(Shift shift) {
        shifts.add(shift);
    }

    // Simple toString() for displaying employee info
    @Override
    public String toString() {
        return name + " (" + position + ") - ID: " + employeeID;
    }

    // Getters (no setters to protect data integrity)
    public String getEmployeeID() { return employeeID; }
    public String getName() { return name; }
    public String getPosition() { return position; }
    public double getHourlyRate() { return hourlyRate; }
    public List<Shift> getShifts() { return shifts; }
}