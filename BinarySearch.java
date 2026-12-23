import java.util.Scanner;

public class BinarySearch {
     public int search(int[] nums, int target) {
       
   int lowest_index=0;
        int highest_index = nums.length - 1;
        while(lowest_index <= highest_index )
        {
            int mid= lowest_index +( highest_index - lowest_index )/2;
            if(nums[mid] == target)
            {
                return mid;
            }
            if(nums[mid] > target)
            {
                highest_index = mid - 1;
            }
            if(nums[mid] < target)
            {
                lowest_index= mid  + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch obj=new BinarySearch();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int[] nums=new int[size];
        System.out.println("Enter value into array list");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Enter target value");
        int target = sc.nextInt();
        int result = obj.search(nums, target);
        System.out.println("Target Index : "+result);
    }
}
