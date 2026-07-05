class DaysInYear {
    public static void main(String[] args) {

        for (int year = 2000; year <= 2020; year++) {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))
                System.out.println(year + " : 366 days");
            else
                System.out.println(year + " : 365 days");
        }
    }
}
