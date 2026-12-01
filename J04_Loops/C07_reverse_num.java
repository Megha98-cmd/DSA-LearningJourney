package J04_Loops;

public class C07_reverse_num {
    public static void main(String args[]){
        int n = 12345; // Example number

        while(n > 0){
            int lastDigit = n % 10;
            System.out.print(lastDigit);
            n = n / 10;
        }
        System.out.println();
    }
}
