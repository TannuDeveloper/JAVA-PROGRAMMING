import java.util.Scanner;

public class ValidNumber {

    public boolean isNumber(String s)
    {
        // Remove extra space from beginning and end
        s=s.trim();
       boolean digitSeen = false;
       boolean dotSeen = false;
       boolean expSeen = false;
    // Traverse each character of the string
       for(int i=0;i<s.length();i++)
       {
        // Get current character
         char ch=s.charAt(i);
        //  Check whether character is a digit
         if(ch >= '0' && ch <= '9')
         {
            digitSeen = true;
         }
        //  Check decimal point
         else if(ch=='.')
         {
            // Check duplicate decimal or decimal after exponent
            if(dotSeen || expSeen)
            {
                return false;
            }
            dotSeen = true;
         }
        //  Check exponent
        else if(ch == 'e' || ch == 'E')
         {
            // Check duplicate exponent or missing digit before it
           if(expSeen || !digitSeen)
           {
            return false;
           }
           expSeen = true;
        // Reset digit status for checking after exponent
           digitSeen = false;
         }
        //  Check positive and negative sign
         else if(ch == '+' || ch == '-')
         {
            // Sing is allwed only at beginning or after e / E
            if(i!=0 && s.charAt(i - 1) !='e' && s.charAt(i - 1) != 'E')
            {
                return false;
            }
         }
        //  Reject any other character
         else
         {
            return  false;
         }
       }
    //  Return true if the number ends with a digit
       return digitSeen;
    }
    
    public static void main(String[] args) {
        ValidNumber obj=new ValidNumber();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        System.out.println(obj.isNumber(s));
    }
}
