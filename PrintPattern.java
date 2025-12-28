public class PrintPattern {
    static void printPattern(int n, int original) {
        System.out.print(n + " "); 

        if (n <= 0) { 
            return;
        }

        printPattern(n - 5, original); 

        System.out.print(n + " "); 
    }

    public static void main(String[] args) {
        int n=10;
        printPattern(n, n);
    }
}
