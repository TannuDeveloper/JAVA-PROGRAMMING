import java.util.Scanner;
public class Solution{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter array size");
         int size=sc.nextInt();
         int ar[]=new int[size];
         System.out.println("Enter postion");
         int k=sc.nextInt();
         int i=0;
         int arr[]=new int[size];
         System.out.println("Enter value into array list");
         for(int j=0;j<size;j++)
         {
            ar[j]=sc.nextInt();
         }

         for( i=0;i<size;i++)
            {
                if((i+k) < size)
                {
                    arr[i +k] = ar[i];
                }
                else{
                    int p=(i + k)%size;
                    arr[p]=ar[i];
                }
            } 

            for(int j=0;j<size;j++)
            {
                System.out.print(arr[j] + " ");
            }
    }
}