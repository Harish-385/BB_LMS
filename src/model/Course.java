package model;

public class Course {

    private int courseId;
    private String courseName;
    private String duration;
    private String trainerName;
    private int trainerId;
    private double fees;
    private String description;

    public Course() {
    }

    public Course(int courseId, String courseName, String duration,
                  String trainerName, double fees, String description) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
        this.trainerName = trainerName;
        this.fees = fees;
        this.description = description;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public double getFees() {
        return fees;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}