public class Student implements Cloneable {

    private String studentName;
    private String studentId;
    private CourseList courseList;

    public Student() {}

    public Student(String studentName, String studentId, int courseCapacity) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.courseList = new CourseList(courseCapacity);
    }

    // Copy constructor
    public Student(Student other) {
        this.studentName = other.studentName;
        this.studentId = other.studentId;
        this.courseList = new CourseList(other.courseList); // deep copy
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void addCourse(Course course) {
        courseList.add(course);
    }

    public void removeCourse(int i) {
        courseList.remove(i);
    }

    public void showCourses() {
        System.out.println("Courses of " + studentName + ":");
        courseList.displayCourses();
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new Student(this);
    }
}
