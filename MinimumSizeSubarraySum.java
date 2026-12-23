import java.util.Scanner;

public class MinimumSizeSubarraySum {
    
    public int minSubArrayLen(int target, int[] nums) {
        int sum=0;
        int minLength=Integer.MAX_VALUE;
        int left=0;
        // Traversal the array using right pointer
        for(int right=0; right < nums.length;right++)
        {
            // Add current element to sum 
            sum=sum+nums[right];
            // Check if sum is greater than or equal to target
            while( sum >= target)
            {
                // Calculate current window length
                int length=right-left + 1;
                // Update minimum length
                minLength=Math.min(minLength,length);
                // Remove left element from sum
                sum=sum-nums[left];
                // Move left pointer forward
                left++;
            }
         }
            // If no subarray is found,return 0
            if(minLength == Integer.MAX_VALUE)
            {
                return 0;
              }
     return minLength;
    }
    public static void main(String[] args) {
        MinimumSizeSubarraySum obj=new MinimumSizeSubarraySum();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int[] nums=new int[size];
        System.out.println("Enter value into array List");
        for(int i=0;i<size;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Enter target value");
        int target=sc.nextInt();
        System.out.println("Minimum Subarray Length: "+ obj.minSubArrayLen(target, nums));
    }
}
