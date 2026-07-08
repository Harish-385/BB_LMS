package model;

public class Material {

    private int materialId;
    private int courseId;
    private String title;
    private String fileName;
    private String uploadDate;

    public Material() {
    }

    public Material(int materialId, int courseId, String title,
                    String fileName, String uploadDate) {

        this.materialId = materialId;
        this.courseId = courseId;
        this.title = title;
        this.fileName = fileName;
        this.uploadDate = uploadDate;
    }

    public int getMaterialId() {
        return materialId;
    }

    public void setMaterialId(int materialId) {
        this.materialId = materialId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    private String courseName;

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }
}