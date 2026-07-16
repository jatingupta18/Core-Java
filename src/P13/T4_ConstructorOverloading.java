package P13;

public class T4_ConstructorOverloading {
    public static void main(String[] args) {

        // Object of Class
        Student3 s1=new Student3();
        Student3 s2=new Student3("Rohit");
        Student3 s3=new Student3("Rahul",22);
        Student3 s4=new Student3("Ram",23,102);
        Student3 s5= new Student3("Shyam",22,100,"OIST");

        // Print
        System.out.println(s5.name);
        System.out.println(s5.age);
        System.out.println(s5.rollNumber);
        System.out.println(s5.college);
    }
}

class Student3{
    String name;
    int age;
    int rollNumber;
    String college;

        // Constructor Overloading
    Student3(){
    }

    Student3(String name){
        this.name = name;
    }

    Student3(String name, int age){
        this.name = name;
        this.age = age;
    }

    Student3(String name, int age, int rollNumber) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }
    Student3(String name, int age, int rollNumber, String college) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;
    }

}
