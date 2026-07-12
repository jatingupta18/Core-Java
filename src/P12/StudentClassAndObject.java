package P12;

public class StudentClassAndObject {
    public static void main(String[] args) {

        // Object of StudentCLass

        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Aditya";
        s1.age = 28;
        s1.rollNumber = 101;
        s1.college = "OIST";

        s2.name = "Rohit";
        s2.age = 28;
        s2.rollNumber = 102;
        s2.college = "OIST";

        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();
    }
}


// StudentClass

class Student{

    // Characteristics of student
    String name;
    int age;
    int rollNumber;
    String college;

    // Behaviour of Student
    void markAttendance() {
        System.out.println("Attendance marked by" + " " + name);
    }

    // To Print
    void print() {
        System.out.println(name + " , " + age + " , " + rollNumber + " , " + college);
    }

}

