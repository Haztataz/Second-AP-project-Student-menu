public class Student {

    private String fullName;
    private int studentId;
    private Double apGrade;
    private Integer numOfPresentSessions;

    public Student(String fullName, int studentId) {
        this.fullName = fullName;
        this.studentId = studentId;
        this.apGrade = null;
        this.numOfPresentSessions = null;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setApGrade(Double apGrade) {
        this.apGrade = apGrade;
    }

    public Double getApGrade() {
        return apGrade;
    }

    public void setNumOfPresentSessions(Integer numOfPresentSessions) {
        this.numOfPresentSessions = numOfPresentSessions;
    }

    public Integer getNumOfPresentSessions() {
        return numOfPresentSessions;
    }

    public boolean hasApGrade() {
        return apGrade != null;
    }

    public boolean hasNumOfPresentSessions() {
        return numOfPresentSessions != null;
    }
}
