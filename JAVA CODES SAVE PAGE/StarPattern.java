public class StarPattern {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            // Print spaces
            for (int j = i; j < rows; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int k = 1; k < (i * 2); k++) {
                System.out.print("*");
            }

            // New line
            System.out.println();
        }
    }
}

