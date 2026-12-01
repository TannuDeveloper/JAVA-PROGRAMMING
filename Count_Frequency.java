import java.util.Scanner;

public class Count_Frequency {
 
    public String[] count(String[] str)
    {
        String[] result =new String[str.length];
        int[] frequency=new int[str.length];
         int count=0;
        for(int i=0;i<str.length;i++)
        {
            boolean found= false;
            for(int j=0;j<count;j++)
            {
                if(str[i].equals(result[j]))
                {
                    frequency[j]++;
                    // System.out.println("Frequency count = "+frequency[j]++);
                    found = true;
                    break;
                
                }
            }
            // Store unique string
            if(!found)
            {
                result[count]=str[i];
                frequency[count]=1;
                count++;
            }
        }
        // strore frequency in string array
        String[] answer =new String[count];
        for(int j=0;j<count;j++)
        {
            answer[j]= result[j] + " = "+frequency[j];
        }
    return answer;
    }

    public static void main(String[] args) {
        Count_Frequency obj=new Count_Frequency();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size");
        int size=sc.nextInt();
        sc.nextLine();
        String str[]=new String[size];
         for(int i=0;i<str.length;i++)
         {
            System.out.println("Enter string");
            str[i]=sc.nextLine();
         }
         
         String s[]=obj.count(str);
         System.out.println("Display all value");
         for(int j=0;j<s.length;j++)
         {
            System.out.print(s[j]+ " ");
         }
        
    }
}
