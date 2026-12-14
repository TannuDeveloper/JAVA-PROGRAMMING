import java.util.Scanner;

public class SingleNumber {

     public int singleNumber(int[] nums) {
      
       for(int i=0;i<nums.length;i++)
       {
        int count=0;
         for(int j=0;j<nums.length;j++)
         {
           if(nums[i] == nums[j])
           {
            count++;
           }  
         }
         if(count==1)
         {
            return nums[i];
         }
       }
       return -1;
    }
 

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int[] nums = new int[size];
        System.out.println("Enter value into array list");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
       SingleNumber obj=new SingleNumber();
       System.out.println("Single Number = "+obj.singleNumber(nums));
    }
}