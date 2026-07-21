package P14;

public class T2_PassingObject {
    public static void main(String[] args) {
        Random r1 = new Random(4,5);
        System.out.println(r1.x + "," + r1.y); // op : 4,5
        addTen(r1);
        System.out.println(r1.x + "," + r1.y);  // op : 14, 15
    }

    // Method
    static void addTen(Random r){
        r.x = r.x + 10;
        r.y = r.y + 10;
    }
}
 // Random Class
class Random{
    int x;
    int y;

    Random(int x, int y){  // Parametrized Constructor
        this.x = x;
        this.y = y;
    }
}


/*
When function addTen is call, Output expected 14, 15 and comes 14, 15

Original object changes.
Why?
Because copy of the reference is passed, and both references point to the same object.
Java hamesha pass by value hai, object ke case me jo value copy hoti hai, wo reference (address) hota hai.
 */
