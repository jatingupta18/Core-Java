package P14;

public class T1_CallByValue {
    public static void main(String[] args) {
        int x = 4;
        int y = 5;

        System.out.println(x + "," + y);
        addTen(x, y);
        System.out.println(x + "," + y);   // op: 4,5
    }

    static void addTen(int x, int y){
        x = x + 10;
        y = y + 10;
    }

}

/*
When function addTen is call, Output expected 14, 15 but comes 4,5

Original values remain unchanged.
Reason: Copies of x and y are passed.

Note : Java is ALWAYS Call by Value.
 */
