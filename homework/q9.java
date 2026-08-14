abstract class Course {

    int courseId;
    String courseName;
    String instructor;
    double baseFee;

    Course(int id, String name, String instructor, double fee) {
        this.courseId = id;
        this.courseName = name;
        this.instructor = instructor;
        this.baseFee = fee;
    }

    abstract double calculateFee();

    void display() {
        System.out.println("Course: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Final Fee: Rs." + calculateFee());
    }
}

class ProgrammingCourse extends Course {

    ProgrammingCourse(int id, String name, String instructor, double fee) {
        super(id, name, instructor, fee);
    }

    @Override
    double calculateFee() {
        return baseFee + 2000;
    }
}

class DataScienceCourse extends Course {

    DataScienceCourse(int id, String name, String instructor, double fee) {
        super(id, name, instructor, fee);
    }

    @Override
    double calculateFee() {
        return baseFee + 3000;
    }
}

class CloudCourse extends Course {

    CloudCourse(int id, String name, String instructor, double fee) {
        super(id, name, instructor, fee);
    }

    @Override
    double calculateFee() {
        return baseFee + 4000;
    }
}

public class q9 {
    public static void main(String[] args) {

        Course c1 = new ProgrammingCourse(1,"Java","Arun",5000);
        Course c2 = new DataScienceCourse(2,"ML","Kumar",6000);
        Course c3 = new CloudCourse(3,"AWS","Priya",7000);

        c1.display();
        c2.display();
        c3.display();
    }
}