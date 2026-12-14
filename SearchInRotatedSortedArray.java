import java.util.Scanner;

public class SearchInRotatedSortedArray {
    public  int search(int[] nums,int target)
    {
      int start=0;
      int end=nums.length-1;
      while(start <= end)
      {
        int mid=start + (end - start)/2;
        if(nums[mid] == target)
        {
            return mid;
        }
        if(nums[mid] >= nums[start])
        {
           if(target >= nums[start] && target <= nums[mid])
           {
            end = mid -1;
           }
           else
           {
            start = mid +1;
           }
        }
        else
        {
            if(target >= nums[mid] && target <= nums[end])
            {
                start = mid + 1;
            }
            else
            {
                end = mid - 1;
            }
        }
      }
      return -1;
    }
    
    public static void main(String[] args) {
        SearchInRotatedSortedArray obj=new SearchInRotatedSortedArray();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int[] nums=new int[size];
        System.out.println("Enter value into array list");
        for(int i=0;i<size;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Enter target value");
        int target=sc.nextInt();
        System.out.println(obj.search(nums, target));
    }
}
