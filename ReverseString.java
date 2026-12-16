import java.util.Scanner;

public class ReverseString {
    
    public void reverse(char[] s)
    {
        int i=0;
        int j=s.length-1;
        while(i<j)
        {
         char temp=s[i];
         s[i]=s[j];
         s[j]=temp;
         i++;
         j--;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        char[] s=new char[size];
        System.out.println("Enter value into array list");
        for(int i=0;i<size;i++)
        {
           s[i]=sc.next().charAt(0);
        }
        ReverseString obj=new ReverseString();
        obj.reverse(s);
        for(int i=0;i<size;i++)
        {
            System.out.print(s[i]+" ");
        }
    }
}
