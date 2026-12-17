package J05_Patterns;

public class C01_starPattern {
    public static void main(String args[]) {
        int n = 4; // You can change the value of n to adjust the size of the pattern
        for(int line = 1; line <=n; line++) {
            for (int star=1; star<=line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
