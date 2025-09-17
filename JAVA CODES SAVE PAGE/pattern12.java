public class pattern12 {
     public static void main(String[] args) {
        int n = 5; // Height of the triangle

        for (int i = n; i >= 1; i--) {
            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Move to the next line
            System.out.println();
        }
    }
}
