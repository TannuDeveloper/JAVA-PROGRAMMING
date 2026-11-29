import java.util.Scanner;

public class RomanToInteger {
  
     public int romanToInt(String s) {
        int sum=0;
        int prev=0;
        for(int i=s.length()-1;i>=0;i--)
        {
          int value =0;
          if(s.charAt(i)=='I')
            value = 1;
          if(s.charAt(i) == 'V')
            value = 5;
          if(s.charAt(i) == 'X')
            value = 10;
          if(s.charAt(i) == 'L')
            value= 50;
          if(s.charAt(i) == 'C')
            value = 100;
           if(s.charAt(i) == 'D')
            value = 500;
           if(s.charAt(i) == 'M')
            value = 1000;
           if(value < prev)
            {
                sum = sum - value;
            } 
            else{
                sum = sum +value;
            }
            prev = value;
        }
        return sum;
    }

    public static void main(String[] args) {
        RomanToInteger obj=new RomanToInteger();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String s=sc.nextLine();
        System.out.println(obj.romanToInt(s));
    }
}
