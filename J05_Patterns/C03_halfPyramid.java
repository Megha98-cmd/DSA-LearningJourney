package J05_Patterns;

public class C03_halfPyramid {
    public static void main(String args[]) {
        int n = 5;

        for (int line=1; line<=n; line++) {
            for(int number=1; number<=line; number++) {
                System.out.print(number);
            } 
            System.out.println();
        }
    }
}
