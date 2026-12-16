import java.util.Scanner;

public class ValidPalindrome {
     public boolean isPalindrome(String s) {
      
    s=s.toLowerCase();
      int left=0;
      int right=s.length() - 1;
       // Skip character from both sides
      while(left < right)
      {
        // Skip special characters from left
        if(!Character.isLetterOrDigit(s.charAt(left)))
        {
            left++;
        }
        // Skip specail characters from right
        else if(!Character.isLetterOrDigit(s.charAt(right)))
        {
            right--;
        }
        // Compare both characters
        else if(s.charAt(left)!=s.charAt(right))
        {
            return false;
        }
        else
        {
            left++;
            right--;
        }
      }
      return true;
    }

    public static void main(String[] args) {
        ValidPalindrome obj=new ValidPalindrome();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        boolean flag =obj.isPalindrome(s);
        if(flag)
        {
            System.out.println("Valid Palindrome");
        }
        else{
            System.out.println("Not Valid Palindrome");
        }
    }
}
