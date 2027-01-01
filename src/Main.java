import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static SchoolSystem schoolSystem = new SchoolSystem();

    public static void main(String[] args) {

        // skapa kurser
        schoolSystem.createCourse("Java 2");
        schoolSystem.createCourse("Java 1");

        boolean running = true;

        while (running) {
            System.out.println("\n--- School System ---");
            System.out.println("1. Create student");
            System.out.println("2. Add student to course");
            System.out.println("3. Show students");
            System.out.println("0. Exit");

            int choice = readNumber("Choose: ");

            if (choice == 1) {
                createStudent();
            } else if (choice == 2) {
                addStudentToCourse();
            } else if (choice == 3) {
                showStudents();
            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void createStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        while (name.isEmpty()) {
            System.out.print("Name can't be empty, try again: ");
            name = scanner.nextLine().trim();
        }

        System.out.print("Enter student email: ");
        String email = scanner.nextLine().trim();

        // enkel kontroll: något före @ och en punkt efter
        while (!email.matches("[^@ ]+@[^@ ]+\\.[^@ ]+")) {
            System.out.print("Invalid email, try again: ");
            email = scanner.nextLine().trim();
        }

        Student student = schoolSystem.createStudent(name, email);
        System.out.println("Student created!");
        System.out.println(student.getUserInfo());
    }

    private static void addStudentToCourse() {
        if (schoolSystem.getStudents().isEmpty()) {
            System.out.println("There are no students yet.");
            return;
        }

        showStudents();
        Student student = schoolSystem.findStudentById(readNumber("Enter student ID: "));

        while (student == null) {
            System.out.println("Student not found!");
            student = schoolSystem.findStudentById(readNumber("Enter student ID: "));
        }

        System.out.println("Available courses:");
        for (Course c : schoolSystem.getCourses()) {
            System.out.println(c.getCourseId() + " - " + c.getCourseName());
        }

        Course course = schoolSystem.findCourseById(readNumber("Enter course ID: "));

        while (course == null) {
            System.out.println("Course not found!");
            course = schoolSystem.findCourseById(readNumber("Enter course ID: "));
        }

        if (schoolSystem.registerStudentToCourse(student, course)) {
            System.out.println(student.getName() + " registered to " + course.getCourseName());
        } else {
            System.out.println(student.getName() + " is already registered to " + course.getCourseName());
        }
    }

    private static void showStudents() {
        if (schoolSystem.getStudents().isEmpty()) {
            System.out.println("There are no students yet.");
            return;
        }

        for (Student s : schoolSystem.getStudents()) {
            System.out.println("\n" + s.getUserInfo());
            System.out.println("Courses:");

            for (Course c : s.getCourses()) {
                System.out.println("- " + c.getCourseName());
            }
        }
    }

    // frågar tills användaren skriver ett nummer
    private static int readNumber(String text) {
        while (true) {
            System.out.print(text);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
