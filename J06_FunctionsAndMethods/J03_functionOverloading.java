package J06_FunctionsAndMethods;

public class J03_functionOverloading {
    public static void main (String args []) {

    //func to calc sum of 2 nums
    public static int sum(int a, int b) {
        return a + b;
    }

    //func to calc sum of 3 nums
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String args[]) {
        System.out.println(sum(10, 20)); // calls the first sum function
        System.out.println(sum(10, 20, 30)); // calls the second sum
    }
 }    
}
