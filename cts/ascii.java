import java.util.*;
class ascii{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        /*char ch=sc.next().charAt(0);
        int ascii=(int)ch;
        System.out.println(ascii);
        */
       int n=sc.nextInt();
       int[] arr=new int[n];
       for(int i=0;i<n;i++)
       {
        arr[i]=sc.nextInt();
       }
       for(int i=0;i<n;i++)
       {
        char a=(char)arr[i];
        System.out.print(a+" ");
       }
    }

}