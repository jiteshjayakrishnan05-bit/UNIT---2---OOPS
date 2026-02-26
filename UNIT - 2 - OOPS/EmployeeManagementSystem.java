import java.util.Scanner;

abstract class Course {

    
    private int courseId;
    private String courseName;
    private String instructorName;
    private int duration;
    private double fee;

    
    public Course(int courseId, String courseName, String instructorName,
                  int duration, double fee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.duration = duration;
        this.fee = fee;
    }

    
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public int getDuration() {
        return duration;
    }

    public double getFee() {
        return fee;
    }

    
    public abstract void displayCourseDetails();
}


class OnlineCourse extends Course {

    public OnlineCourse(int courseId, String courseName, String instructorName,
                        int duration, double fee) {
        super(courseId, courseName, instructorName, duration, fee);
    }

    
    public void displayCourseDetails() {
        System.out.println("\n Course Details :");
        System.out.println("Course ID      : " + getCourseId());
        System.out.println("Course Name    : " + getCourseName());
        System.out.println("Instructor     : " + getInstructorName());
        System.out.println("Duration       : " + getDuration() + " weeks");
        System.out.println("Course Fee     : ₹" + getFee());
    }
}


public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Enter Instructor Name: ");
        String instructorName = sc.nextLine();

        System.out.print("Enter Course Duration (in weeks): ");
        int duration = sc.nextInt();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();

        
        Course course = new OnlineCourse(courseId, courseName, instructorName, duration, fee);

        
        course.displayCourseDetails();

        sc.close();
    }
}