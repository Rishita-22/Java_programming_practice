class Test {
    public static void main(String[] args) {
        for (int i = 65; i <= 68; i++) {
            for (int j = 65; j <= i; j++) {
                System.out.print((char) i + "\t");
            }
            System.out.println(); 
        }
    }
}

