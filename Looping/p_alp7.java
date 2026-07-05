class Test {
    public static void main(String[] args) {
        for (int i = 68; i >= 65; i--) {
            for (int j = 65; j <= i; j++) {
                System.out.print((char) i + "\t");
            }
            System.out.println(); 
        }
    }
}

