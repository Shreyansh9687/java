public class pattern8 {
     public static void main(String[] args) {
        int n = 5; // Size of the rhombus

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int space = 1; space < i; space++) {
                System.out.print(" ");
            }

            // Print stars and spaces for hollow part
            for (int j = 1; j <= n; j++) {
                // Print stars at the borders
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            // Move to next line
            System.out.println();
        }
    }
}
