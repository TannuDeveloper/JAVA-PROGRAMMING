import java.util.Scanner;

public class ProbationCalculator{
      
    public static boolean LeapYear(int  year)
    {
        if(year % 4 ==0 && year % 100 !=0 || year % 400 == 0)
        {
            return true;
        }
        return  false;
    }
  
    public static String probationDate(String jointDate,int days)
    {
        String date[]=jointDate.split("-");
        int year=Integer.parseInt(date[0]);
        int month= Integer.parseInt(date[1]);
        int day = Integer.parseInt(date[2]);
        for(int i=0;i<days;i++)
        {
            day++;
            int maxDays=0;
            switch(month)
            {
                case 4:
                case 6:
                case 9:
                case 11:maxDays = 30; 
                          break;
                case 2:maxDays = LeapYear(year) ? 29 :28;
                         break;
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12: maxDays = 31;
                          break;
                default:System.out.println("Invalid month");
            }             

            if(day > maxDays)
            {
               day = 1;
               month++;
               if(month > 12)
               {
                month = 1;
                 year++;
               }
            }

        }
        String m = (month < 10) ? "0" + month : String.valueOf(month);
        String d = (day < 10) ? "0" + day : String.valueOf(day);
        return year + "-"+ m +"-" + d;
    }
    public static void main(String[] args) { 
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter join date (YYYY - MM - DD)");
       String joinDate = sc.nextLine();
       System.out.println("Enter days");
       int days=sc.nextInt();
       System.out.println(probationDate(joinDate, days));    
    }
}
