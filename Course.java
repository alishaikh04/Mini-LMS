public class Course implements Cloneable {

    private String courseName;
    private String courseCode;

    public Course() {}

    public Course(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    // Copy constructor
    public Course(Course other) {
        this.courseName = other.courseName;
        this.courseCode = other.courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new Course(this); // deep copy
    }

    @Override
    public String toString() {
        return "Course Name: " + courseName + " | Course Code: " + courseCode;
    }
}

