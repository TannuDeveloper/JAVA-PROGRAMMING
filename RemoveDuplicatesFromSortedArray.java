import java.util.Scanner;

public class RemoveDuplicatesFromSortedArray {
        
    public int removeDuplicate(int[] nums)
    {
        int k=1;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i] != nums[i -1])
            {
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
    public static void main(String[] args) {
        RemoveDuplicatesFromSortedArray obj=new RemoveDuplicatesFromSortedArray();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int[] nums=new int[size];
        System.out.println("Enter value into array list");
        for(int i=0;i<size;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Number of unique elements: "+obj.removeDuplicate(nums));
    }
}
