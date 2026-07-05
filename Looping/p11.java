class Test {
    public static void main(String[] args) {

        int i, j;

        for (i = 4; i >= 1; i--) {

            // Print left side increasing numbers
            for (j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // Special case for the first row (i == 4)
            if (i == 4) {
                for (j = i - 1; j >= 1; j--) {
                    System.out.print(j);
                }
                System.out.println();
                continue;   // skip the remaining loops for this row
            }

            // Print spaces in middle
            for (j = 1; j <= 2 * (4 - i) - 1; j++) {
                System.out.print(" ");
            }

            // Print right side decreasing numbers
            for (j = i; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
