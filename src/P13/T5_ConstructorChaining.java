package P13;

public class T5_ConstructorChaining {
    public static void main(String[] args) {
        Student4 s1=new Student4();
//        Student4 s2=new Student4("Rohit");
//        Student4 s3=new Student4("Rahul",22);
//        Student4 s4=new Student4("Ram",23,102);
//        Student4 s5= new Student4("Shyam",22,100,"OIST");

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNumber);
        System.out.println(s1.college);
    }
}


class Student4{
    String name;
    int age;
    int rollNumber;
    String college;

    // Constructor Chaining
    Student4(){
    this("Unknown");
        System.out.println("I am in 1st Constructor");
    }

    Student4(String name){
        this(name, 0);
        System.out.println("I am in 2nd Constructor");
    }

    Student4(String name, int age){
        this(name, age, 0);
        System.out.println("I am in 3rd Constructor");
    }

    Student4(String name, int age, int rollNumber){
        this(name, age, rollNumber, "Unknown");
        System.out.println("I am in 4th Constructor");
    }

    Student4(String name, int age, int rollNumber, String college){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;
        System.out.println("I am in 5th Constructor");
    }
}

/*  // Note:

- Ham ek Constructor ko dusre Constructor se bhi call kar sakte hai using *this* keyword
- this() sirf constructor ke andar use hota hai.
- this() constructor ki first statement honi chahiye.
- Aakhir me control final constructor par aata hai, jahan actual initialization hoti hai.
 */