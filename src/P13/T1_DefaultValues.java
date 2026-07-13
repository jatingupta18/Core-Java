package P13;

public class T1_DefaultValues {
    public static void main(String[] args) {
        Student s1 = new Student();

        // Default values

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNumber);
        System.out.println(s1.college);

        int x = 4;  // local variable
    }
}

class Student{
    String name;
    int age;
    int rollNumber;
    String college;

    void markAttendance() {
        System.out.println("Attendance Marked for student" + name);
    }
}

/*
        Default Values:
Integer ---> 0
floating ---> 0.0
Boolean ---> false
String ---> null
local variable ---> No default values  || as int x; sout(x); --> invalid
*/
