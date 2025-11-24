package finalprojecttester;
/**
 * Represents a single shift worked by an employee
 */
public class Shift {
    private String dayOfWeek; // e.g., "Monday"
    private int duration;     // Duration in hoursP

    /**
     * Constructs a Shift
     * @param dayOfWeek the day of the week
     * @param duration number of hours worked
     */
    public Shift(String dayOfWeek, int duration) {
        if (duration < 0) {
            throw new IllegalArgumentException("Shift duration cannot be negative");
        }
        this.dayOfWeek = dayOfWeek;
        this.duration = duration;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return dayOfWeek + ": " + duration + " hours";
    }
}
