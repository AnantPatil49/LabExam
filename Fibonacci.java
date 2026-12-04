public class Fibonacci {
    public static void main(String[] args) {
        int n = 20;
        long first = 0;
        long second = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(first + (i < n ? " " : "\n"));
            long next = first + second;
            first = second;
            second = next;
        }
    }
}
