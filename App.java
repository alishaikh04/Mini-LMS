public class App {
    public void run() throws CloneNotSupportedException {
        
      CourseList cl = new CourseList(4);
       Course c1 = new Course("Math","CM-101");
       Course c2 = new Course("OOPs","OP-103");
       Course c3 = new Course("Discrete Math", "DS-124");
       Course c4 = new Course("Digital Logic","DL-605");

       cl.add(c1);
       cl.add(c2);
       cl.add(c3);
       cl.add(c4);
        
      cl.displayCourses();


      System.out.println(" Total Number of courses : " + cl.size());

        StudentList list = new StudentList();

        Student s1 = new Student("Ali Shaikh","B24110006019",6);
        Student s2 = new Student("Shahdil Khizar", "B241100060102",6);
        Student s3 = new Student("Hasnain Saboor", "B24110006051",6);
        Student s4 = new Student("Aman Ahmed", "B24110006022",6);
        Student s5 = new Student("Wajihuddin", "B241100060131",6);
        Student s6 = new Student("Micheal","B241100060111",6);

        list.addStudent(s1);
        list.addStudent(s2);
        list.addStudent(s3);
        list.addStudent(s4);
        list.addStudent(s5);
        list.addStudent(s6);

        list.removeStudent(5);

        // Add courses to a specific student
        s1.addCourse(new Course("Operating Systems", "OS-222"));
        s1.addCourse(new Course("Networks", "NW-301"));

      
   for (Student s : list.getStudents()) {
            System.out.println("Students data : " + s.getStudentName() + " (" + s.getStudentId() + ")");
        }
      

      }
    }
