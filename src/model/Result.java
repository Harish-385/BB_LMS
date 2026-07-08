package model;

public class Result {

    private int resultId;
    private int studentId;
    private int courseId;
    private int score;
    private double percentage;
    private String status;
    private String resultDate;
    private String studentName;
    private String courseName;

    // Default Constructor
    public Result() {
    }

    // Parameterized Constructor
    public Result(int resultId, int studentId, int courseId,
                  int score, double percentage, String status) {

        this.resultId = resultId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.score = score;
        this.percentage = percentage;
        this.status = status;
    }

    // Getters and Setters

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResultDate() {
        return resultDate;
    }

    public void setResultDate(String resultDate) {
        this.resultDate = resultDate;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Result{" +
                "resultId=" + resultId +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", score=" + score +
                ", percentage=" + percentage +
                ", status='" + status + '\'' +
                ", resultDate='" + resultDate + '\'' +
                '}';
    }
}
