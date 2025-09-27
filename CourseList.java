public class CourseList implements Cloneable {

    private Course[] courses;
    private int courseCount;

    public CourseList(int capacity) {
        if (capacity < 1) capacity = 1;
        courses = new Course[capacity];
        courseCount = 0;
    }

    // Copy constructor
    public CourseList(CourseList other) {
        this.courses = new Course[other.courses.length];
        this.courseCount = other.courseCount;
        for (int i = 0; i < other.courseCount; i++) {
            this.courses[i] = new Course(other.courses[i]); // deep copy
        }
    }

    public void add(Course other) {
        if (courseCount == courses.length) {
            grow();
        }
        courses[courseCount++] = new Course(other); // avoid aliasing
    }

    private void grow() {
        int newCount = courses.length + 2;
        Course[] newArray = new Course[newCount];
        for (int i = 0; i < courses.length; i++) {
            newArray[i] = courses[i];
        }
        courses = newArray;
    }

    public Course getCourse(int i) {
        if (i >= 0 && i < courseCount) {
            return courses[i];
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + courseCount);
    }

    public void set(int i, Course other) {
        if (i >= 0 && i < courseCount) {
            courses[i] = new Course(other);
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + courseCount);
    }

    public void remove(int i) {
        if (i >= 0 && i < courseCount) {
            for (int j = i; j < courseCount - 1; j++) {
                courses[j] = courses[j + 1];
            }
            courses[courseCount - 1] = null;
            courseCount--;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + courseCount);
    }

    public int size() {
        return courseCount;
    }

    public void displayCourses() {
        for (int i = 0; i < courseCount; i++) {
            System.out.println(courses[i]);
        }
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new CourseList(this);
    }
}

