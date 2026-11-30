import java.util.Scanner;

public class Vowel_Consonant {
 
    public static void Vow_Conso_Num_SpecialChar(String str)
    {
      int vowels=0,consonants=0,digits=0,special_char=0;
      for(int i=0;i<str.length();i++)
      {
        char ch=Character.toLowerCase(str.charAt(i));

         if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
         {
           vowels++;
         }
         else if(ch>='a' && ch<='z')
         {
            consonants++;
         }
         else if(ch>='0'&&ch<='9')
         {
            digits++;
         }
         else
         {
            special_char++;
         }
      }
      System.out.println("Vowel = "+vowels);
      System.out.println("Consonant = "+consonants);
      System.out.println("Number = "+digits);
      System.out.println("Special character = "+special_char);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String str= sc.nextLine();
        str.toUpperCase();
        Vow_Conso_Num_SpecialChar(str);
    }
}
