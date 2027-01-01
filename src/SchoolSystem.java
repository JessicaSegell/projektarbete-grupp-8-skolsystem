import java.util.ArrayList;

public class SchoolSystem {

    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();

    // nästa lediga id
    private int nextStudentId = 1;
    private int nextCourseId = 101;

    public Student createStudent(String name, String email) {
        Student student = new Student(nextStudentId, name, email);
        nextStudentId++;
        addStudent(student);
        return student;
    }

    public Course createCourse(String courseName) {
        Course course = new Course(nextCourseId, courseName);
        nextCourseId++;
        addCourse(course);
        return course;
    }

    private void addStudent(Student student) {
        students.add(student);
    }

    private void addCourse(Course course) {
        courses.add(course);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public Student findStudentById(int studentId) {
        for (Student student : students) {
            if (student.getUserId() == studentId) {
                return student;
            }
        }
        return null;
    }

    public Course findCourseById(int courseId) {
        for (Course course : courses) {
            if (course.getCourseId() == courseId) {
                return course;
            }
        }
        return null;
    }

    // returnerar false om eleven redan går kursen
    public boolean registerStudentToCourse(Student student, Course course) {
        if (student.getCourses().contains(course)) {
            return false;
        }
        student.addCourse(course);
        return true;
    }
}
