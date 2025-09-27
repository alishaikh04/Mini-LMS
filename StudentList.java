import java.util.ArrayList;

public class StudentList implements Cloneable {

    private ArrayList<Student> students;

    public StudentList() {
        this.students = new ArrayList<>();
    }

    // Copy constructor
    public StudentList(StudentList other) {
        this.students = new ArrayList<>();
        for (Student s : other.students) {
            this.students.add(new Student(s)); // deep copy
        }
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(StudentList other) {
        this.students = new ArrayList<>();
        for (Student s : other.students) {
            this.students.add(new Student(s));
        }
    }

    public void addStudent(Student student) {
        students.add(new Student(student));
    }

    public void removeStudent(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
        }
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new StudentList(this);
    }
}
