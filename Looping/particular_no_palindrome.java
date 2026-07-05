class Test
{
    public static void main(String arg[])
    {
        int no=111,temp,rev_no=0;
        temp = no;
        while(no != 0)  
        {
            rev_no = rev_no*10+(no % 10);
            no = no / 10;

        } 
                  
        
        if (rev_no == temp){
            System.out.println("Number is a palindrome");
        }
        else{
            System.out.println("Number is not a palindrome");
        }
    }
}




