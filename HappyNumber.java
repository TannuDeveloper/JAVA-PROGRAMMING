import java.util.Scanner;

public class HappyNumber {

     public boolean isHappy(int n) {
      while(n!=1 && n!=4)
      {
        int sum=0;
        // Calculate square of each digit 
        while(n >0)
        {
            int digit=n % 10;
            sum = sum + digit * digit;
            n = n/10;
        }
        n = sum;
      }  
    //   Check whether number is happy
    return n == 1;
    }

    public static void main(String[] args) {
        HappyNumber obj=new HappyNumber();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        boolean result=obj.isHappy(num);
        if(result)
        {
            System.out.println("Happy Number");
        }
        else{
            System.out.println("Not Happy Number");
        }
    }
}