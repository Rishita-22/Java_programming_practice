class Test {
    public static void main(String[] args) {
        int a = 10, b = 25, c = 20;

        if (a >= b) {
            if (a >= c) {
                System.out.println("Largest = " + a);
            }
        }

        if (b >= a) {
            if (b >= c) {
                System.out.println("Largest = " + b);
            }
        }

        if (c >= a) {
            if (c >= b) {
                System.out.println("Largest = " + c);
            }
        }
    }
}

/* O/P:
Largest = 25