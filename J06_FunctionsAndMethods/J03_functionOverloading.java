package J06_FunctionsAndMethods;

public class J03_functionOverloading {

    //func to calc sum of 2 nums
    public static int sum(int a, int b) {
        return a + b;
    }

    //func to calc sum of 3 nums
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(sum(5, 6)); //calls sum(int a, int b)
        System.out.println(sum(8, 2, 9)); //calls sum(int a, int b, int c)
    }
 }    

