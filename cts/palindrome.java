import java.util.*;
class palindrome{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int rev,sum=0,temp;
        temp=n;
        while(n>0)
        {
            rev=n%10;
            sum=sum*10+rev;
            n=n/10;
        }
        if(temp==sum)
        {
            System.out.println("palindrome");
        }
        else
        {
            System.out.println("not palindrome");
        }
       /*String s=sc.nextLine();
       StringBuilder sb=new StringBuilder(s);
       String rev=sb.reverse().toString();
       if(s.equals(rev))
       {
        System.out.println("palindrome");
       }
       else
       {
        System.out.println("not palindrome");
       }*/
    }
}