import java.util.*;
class lucky_number{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0,digit;
        while(n>0)
        {
            digit=n%10;;
            sum+=digit;
            n=n/10;

        }
        if(sum%3==0 || sum%5==0|| sum%7==0)
        {
            System.out.println("lucky number");
        }
        else
        {
            System.out.println("not lucky number");
        }
    }
}
//sum=String.valueOf(number).map(c->c-'0').sum();