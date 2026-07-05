class Test
{
    public static void main(String arg[])
    {
        int no=11,d=2,c=0;
        while(d <= no/2)  
        {
            if (no%d==0){
                c = 1;   
                break;   
            } 
            d=d+1;       
        }
        

        if (c==0){
            System.out.println("Number is a prime number");
        }
        else{
            System.out.println("Number is not a prime number");
        }
    }
}



