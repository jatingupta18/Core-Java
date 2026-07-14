package P13;

public class T2_Constructors {
    public static void main(String[] args) {

        Student1 s1 = new Student1("Aditya", 28, 101, "OIST");

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNumber);
        System.out.println(s1.college);

        Student s2 = new Student();
    }

}

class Student1 {
    String name;
    int age;
    int rollNumber;
    String college;

             // Default Constructor
    Student1(){
    }

             // Parametrized Constructor
    Student1(String n, int a, int rN, String c){
        name = n;
        age = a;
        rollNumber = rN;
        college = c;
    }
}
