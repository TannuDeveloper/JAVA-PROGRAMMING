import java.util.Arrays;
import java.util.Scanner;

public class ValidAnagram {

   static public boolean isAnagram(String s, String t) {
    if(s.length() != t.length())
     {
        return false;
     }
    char[] ch1=s.toCharArray();
    char[] ch2=t.toCharArray();
    Arrays.sort(ch1);
    Arrays.sort(ch2);
   
     for(int i=0;i<ch1.length;i++)
     {
        if(ch1[i] != ch2[i])
        {
            return false;
        }
     }
     return true;
    }

    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter first string");
      String s=sc.nextLine();
      System.out.println("Enter second string");
      String t=sc.nextLine();
      boolean flag=ValidAnagram.isAnagram(s,t);
      if(flag)
      {
        System.out.println("Valid Anagram");
      }
      else{
        System.out.println("Not a valid Anagram");
      }
    }
}
