import java.util.Scanner;

public class ValidParentheses {

     public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top=-1;
        // Check each character
      for(int i=0;i<s.length();i++)
      {
        char ch = s.charAt(i);
        // Store opening brackets
        if(ch == '(' || ch == '{' || ch == '[')
        {
            stack[++top] = ch;
        }
        // Check closing bracket
        else{
            // Check empty stack 
            if(top==-1)
            {
                return false;
            }
            char temp=stack[top--];
            // Match brackets
            if(ch == ')' && temp !='(' || ch == '}' && temp != '{' || ch == ']' && temp !='[')
            {
                return false;
            } 

        }
      }
      return top == -1;
    }
    public static void main(String[] args) {
        ValidParentheses obj=new ValidParentheses();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        boolean flag=obj.isValid(s);
        if(flag)
        {
            System.out.println("Valid Parentheses");
        }
        else{
            System.out.println("Not valid Parentheses");
        }

    }
}