import java.util.Scanner;

public class RemoveKDigits {
    
     public String removeKdigits(String num, int k) {
      
    //   Create StringBuilder
    StringBuilder sb=new StringBuilder();
    // Traversal each digit
    for(int i=0;i<num.length();i++)
    {
        char ch=num.charAt(i);
        // Remove bigger digit
        while(k > 0 && sb.length() > 0 && sb.charAt(sb.length() -1 ) > ch)
        {
            sb.deleteCharAt(sb.length() - 1);
            k--;
        }
        // Add current digit
        sb.append(ch);
    }
    // Remove remainning digits from end
    while( k > 0)
    {
        sb.deleteCharAt(sb.length() - 1);
        k--;
    }
    // Remove leading zeros
    int i=0;
    while( i < sb.length() && sb.charAt(i) == '0')
    {
        i++;
    }
    // Return zero if return is empty
    if(i==sb.length())
    {
        return "0";
    }
    return sb.substring(i);
    }
    public static void main(String[] args) {
        RemoveKDigits obj=new RemoveKDigits();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        String num=sc.nextLine();
        System.out.println("Enter k:");
        int k=sc.nextInt();
        // Call method
        String result=obj.removeKdigits(num, k);
        // Print result
        System.out.println("Result: "+result);
    }
}
