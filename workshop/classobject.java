
class Course {
    // Attributes
    String courseName;
    int duration; // in weeks
    String instructor;

    // Method
    void displayCourseDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " weeks");
        System.out.println("Instructor: " + instructor);
    }
}

public class classobject {
    public static void main(String[] args) {
        // Creating object of Course class
        Course javaCourse = new Course();
        Course pythonCourse = new Course();
        /*javaCourse.courseName = "Java Full Stack Development";
        javaCourse.duration = 12;
        javaCourse.instructor = "Mr. Arjun";*/

        pythonCourse.courseName = "Python for Data Science";
        pythonCourse.duration = 10;
        pythonCourse.instructor = "Ms. Priya";

        pythonCourse.displayCourseDetails();
    }
}
