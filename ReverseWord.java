import java.util.Scanner;

public class ReverseWord {
 
   static  String reverseWord(String s)
    {
        String result="";
        s=s.trim();
        String arr[]=s.split(" ");
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i].equals(" "))
            {
                continue;
            }
            else{
                result = result + arr[i] + " ";
            }
        }
        return result;
    }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter string");
    String s=sc.nextLine();
    System.out.println("Reverse Word is = " + ReverseWord.reverseWord(s));
   }
 
}