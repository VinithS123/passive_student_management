package college;

public class Student {
    private String studentName;
    private int year;
    private String section;
    private String department;
    private float percentage;

    public Student(String studentName, int year, String section, String department, float percentage) {
        this.studentName = studentName;
        this.year = year;
        this.section = section;
        this.department = department;
        this.percentage = percentage;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    @Override
    public String   toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", year=" + year +
                ", section='" + section + '\'' +
                ", department='" + department + '\'' +
                ", percentage=" + percentage +
                '}';
    }
}
