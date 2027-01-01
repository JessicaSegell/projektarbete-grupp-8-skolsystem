import java.util.ArrayList;
public class Student extends User {

    private ArrayList<Course> courses = new ArrayList<>();

    public Student(int userId, String name, String email) {
        super(userId, name, email);
    }
    @Override
    public String getUserInfo() {
        return "Student\n" + super.getUserInfo();
    }
    public void addCourse(Course course) {
        courses.add(course);
    }
    public ArrayList<Course> getCourses() {
        return courses;
    }

}