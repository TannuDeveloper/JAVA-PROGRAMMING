import java.util.Scanner;

public class LengthOfLastWord{

    public int lengthOfLastWord(String s) {
        int count =0;
        s=s.trim();
        for(int i=s.length()-1;i>=0;i--)
        {
            char ch = s.charAt(i);
            if(ch!=' ')
            {
                count++;
            }
            else
            {
                return count;
            }
        }
        return count;
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a string");
       String s=sc.nextLine();
     // Create object 
     LengthOfLastWord obj=new LengthOfLastWord();
    int length= obj.lengthOfLastWord(s);
    System.out.println("Length of last word = "+length); 
    }
}