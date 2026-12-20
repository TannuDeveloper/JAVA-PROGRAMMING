import java.util.Scanner;

public class SmallestPalindromic {
    public String smallestPalindrome(String s) {
        // Count frequency of charaters
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++)
        {
            freq[s.charAt(i)-'a']++;
        }
        // Create first half andd middle
        String first="";
        String middle="";
        for(int i=0;i<26;i++)
        {
            // Add half of each character
            for(int j=0;j<freq[i]/2;j++)
            {
                first=first+(char)(i + 'a');
            }
            // Add odd frequency character in middle
            if(freq[i] % 2 !=0)
            {
                middle = middle +(char)(i+'a');
            }
        }
        // Reverse the first half
        String second = new StringBuilder(first).reverse().toString();
        // Combine all parts
        return first + middle +second;
    }
    public static void main(String[] args) {
        SmallestPalindromic obj=new SmallestPalindromic();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String s=sc.nextLine();
        String result=obj.smallestPalindrome(s);
        System.out.println("Output: "+result);

    }
}
