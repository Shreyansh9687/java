public class pattern10 {
    public static void main(String[] args) {
        int n = 5; // Height of the triangle

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                // Print '*' at the borders or last row
                if (j == 1 || j == i || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            // Move to next line after each row
            System.out.println();
        }
    }
}
