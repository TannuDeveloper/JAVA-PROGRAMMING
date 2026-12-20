import java.util.Arrays;
import java.util.Scanner;

public class LargestNumber {
    public String largestNumber(int[] nums) {
        // Convert integer array into String array
        String[] arr=new String[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            arr[i]=String.valueOf(nums[i]);
        }
        // Sort string to form the largest number
        Arrays.sort(arr,(a,b)->(b + a).compareTo(a+b));
        // Check if all number are zero
        if(arr[0].equals("0"))
        {
            return "0";
        }
        // Create stringBuilder to store result
        StringBuilder result =new StringBuilder();
        // Join all sorted string
        for(String str:arr)
        {
            result.append(str);
        }
        // Return the largest number
        return result.toString();
    }

    public static void main(String[] args) {
        LargestNumber obj=new LargestNumber();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        // Create integer array
        int[] num=new int[size];
        System.out.println("Enter array elements");
        for(int i=0;i<size;i++)
        {
            num[i]=sc.nextInt();
        }
        String result=obj.largestNumber(num);
        System.out.println("Largest Number: "+result);
    }
}
