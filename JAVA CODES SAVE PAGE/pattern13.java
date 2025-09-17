public class pattern13 {
      public static void main(String[] args) {
        int n = 5; // Height of the triangle

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                // Print '*' on borders or at start/end of row
                if (i == n || j == 1 || j == i) {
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
