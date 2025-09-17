public class pattern9 {
    public static void main(String[] args) {
        int n = 5; // Height of the triangle

        for (int i = 1; i <= n; i++) {
            // Print stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Move to the next line after each row
            System.out.println();
        }
    }
}
