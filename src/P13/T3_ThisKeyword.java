package P13;

/*
This keyword current object ke reference ko store karta hai.
It should be the first line of the Constructor
 */

public class T3_ThisKeyword {
    public static void main(String[] args) {
        Student2 s1 = new Student2("Rohit", 28, 101, "OIST");   // Object

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNumber);
        System.out.println(s1.college);
    }
}

class Student2{
    String name;
    int age;
    int rollNumber;
    String college;

    // Without this keyword

//    Student2(String name, int age, int rollNumber, String college){
//        name = name;
//        age = age;
//        rollNumber = rollNumber;
//        college = college;
//    }

    // With this keyword

    Student2(String name, int age, int rollNumber, String college){         // Parametrized Constructor
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;

    }
}
