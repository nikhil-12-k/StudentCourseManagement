package model;

public class Course {
    private int id;
    private String title;
    private String duration;
    private double fee;
    private String name;

    // Constructor
    public Course(int id, String name, double fee, String duration) {
        this.id = id;
        this.setName(name);  // Setting name correctly
        this.fee = fee;
        this.duration = duration;
    }

    // Additional constructor
    public Course(int id, String name, double fee, int duration) {
        this.id = id;
        this.name = name;
        this.fee = fee;
        this.duration = String.valueOf(duration);  // Convert duration to String if needed
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public String getName() {
        return name;  // Return the name properly
    }

    public void setName(String name) {
        this.name = name;  // Properly setting name
    }

    @Override
    public String toString() {
        return "Course [id=" + id + ", title=" + title + ", duration=" + duration + ", fee=" + fee + "]";
    }
}
