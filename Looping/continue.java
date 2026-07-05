class Test {
    public static void main(String[] args) {
        int i = 0;
        while(i < 5) {
            i++;
            if(i == 3) {
                continue; // skip printing 3
            }
            System.out.println(i);
        }
    }
}
