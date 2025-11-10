import java.util.*;
class luckyascii{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=0;i<n;i++)
        {
            char ch=sc.next().charAt(0);
            int ascii=(int)ch;
            if(ascii%2==1 || (i+1)%2==1 || (ascii%2==1 && (i+1)%2==1))
            {
                sum+=ascii*(i+1);
            }
            
        }
        System.out.println(sum);
        /*String s=sc.nextLine();
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            int a=(int)s.charAt(i);
            int index=i+1;
            if(a%2==1||index%2==1||(a%2==1&&index%2==1))
            {
                sum+=a*index;
            }
        }
        System.out.println(sum);
        */
    }
}