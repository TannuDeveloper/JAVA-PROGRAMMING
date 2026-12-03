import java.util.Scanner;

public class StringToInteger {
    
     public int myAtoi(String s) {
        s=s.trim();
         long num=0;
         int i=0;
         int sign=1;
        //  Check sign
     
         if(i<s.length() && s.charAt(i)=='-')
         {
            sign = -1;
            i++;
         }
         else if(i < s.length() && s.charAt(i) == '+')
         {
            i++;
         }
       
        //  Convert string to integer
           while(i< s.length() && s.charAt(i)>='0' && s.charAt(i)<='9') 
           {
            num = num * 10 +(s.charAt(i)-'0');
            
                if(sign * num > Integer.MAX_VALUE)
                {
                    return Integer.MAX_VALUE;
                }
                 if(sign * num < Integer.MIN_VALUE)
                {
                    return Integer.MIN_VALUE;
                }
                i++;
            }
           
   
       return (int)(num * sign); 
        
    
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String s=sc.nextLine();
        StringToInteger obj=new StringToInteger();
        System.out.println(obj.myAtoi(s));
    }
}
