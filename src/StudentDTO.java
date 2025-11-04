public class StudentDTO {

    private String studentId;
    private String studentName;

    public StudentDTO(String id, String name) {
        this.studentId = id;
        this.studentName = name;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }
}
