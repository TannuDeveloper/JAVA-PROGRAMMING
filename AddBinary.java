import java.util.Scanner;

public class AddBinary {
    
     public String addBinary(String a, String b) {
        // Initialize last index of both string
        int i=a.length() - 1;
        int j=b.length() - 1;
        // Initialize carry
        int carry=0;
        // Store the binary addition result
        StringBuilder result = new StringBuilder();
        // Add binary digits from right to left
        while( i >= 0 || j >= 0 || carry > 0)
        {
            // Store carry in sum
            int sum= carry;
            // Add digit of first string
            if(i >= 0)
            {
                sum = sum + a.charAt(i--) - '0';
            }
            // Add digit of second string
            if(j >= 0)
            {
                sum = sum +b.charAt(j--) - '0';
            }
            // Store emainder in result
            result.append(sum % 2);
            // Calculate carry
            carry = sum / 2;
        }
        // Reverse result and return as string
        return result.reverse().toString();
    }

    public static void main(String[] args) {
        AddBinary obj=new AddBinary();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first string");
        String a=sc.nextLine();
        System.out.println("Enter second string");
        String b=sc.nextLine();
        System.out.println("Add Binary = "+ obj.addBinary(a, b));
    }
}
