class Test {
    public static void main(String arg[]) {
        int no = 125;
        while (no == 0) {
            no = no / 10;
        }
        System.out.println(no);  // print outside the loop
    }
}

/* Another process -
class Test {
    public static void main(String arg[]) {
        int no = 125;
        int rev1 = 0, rev2 = 0, temp;

        // First reverse
        temp = no;
        while (temp != 0) {
            rev1 = rev1 * 10 + (temp % 10);
            temp = temp / 10;
        }

        // Second reverse
        temp = rev1;
        while (temp != 0) {
            rev2 = rev2 * 10 + (temp % 10);
            temp = temp / 10;
        }

        // Print only after reversed twice
        System.out.println(rev2);
    }
}
*/

