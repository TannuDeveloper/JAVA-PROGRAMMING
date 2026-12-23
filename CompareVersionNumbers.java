import java.util.Scanner;

public class CompareVersionNumbers {
    
      public int compareVersion(String version1, String version2) {
        // Split both version using dot
      String[] v1=version1.split("\\.");
      String[] v2=version2.split("\\.");
    //   Find maximum numbernof revisions
    int n=Math.max(v1.length,v2.length);
    // Compare each revision
    for(int i=0;i<n;i++)
    {
        int num1=0;
        int num2=0;
        // Get revision from version1
        if(i < v1.length)
        {
            num1=Integer.parseInt(v1[i]);
        }
        // Get revision from version2
        if(i < v2.length)
        {
            num2=Integer.parseInt(v2[i]);
        }
        // Compare both revision
        if(num1>num2)
        {
            return 1;
        }
        if(num1<num2)
        {
            return -1;
        }

    }
    // Both versions are equal
    return 0;
    }

    public static void main(String[] args) {
        CompareVersionNumbers obj=new CompareVersionNumbers();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first string");
        String version1 = sc.nextLine();
        System.out.println("Enter second String");
        String version2=sc.nextLine();
        int result = obj.compareVersion(version1, version2);
        System.out.println(result);
    }
}
