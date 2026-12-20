import java.util.Scanner;

public class IntegerToRoman {
     public String intToRoman(int num) {
      int[] values ={1000,900,500,400,100,90,50,40,10,9,5,4,1};
    //   Store Roman symbols
    String[] roman={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
    // Create StringBuilder
    StringBuilder result=new StringBuilder();
    // Check all integer values
    for(int i=0;i<values.length;i++)
    {
        // Check if number is greater than or equal to value
        while(num >= values[i])
        {
            // Add Roman Symbol
            result.append(roman[i]);
            // Subtract integer value
            num = num - values[i];
        }
    }
    // Return Roman number
    return result.toString();
    }

    public static void main(String[] args) {
        IntegerToRoman obj=new IntegerToRoman();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        String roman=obj.intToRoman(num);
        System.out.println(roman);
    }
}
