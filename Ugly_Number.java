import java.util.Scanner;
public class Ugly_Number {
 
   
      
    public  int nthUglyNumber(int n, int a, int b, int c) {
        long ab  = lcm(a, b);
        long bc  = lcm(b, c);
        long ac  = lcm(a, c);
        long abc = lcm(ab, c);

        long low = 1, high = 2_000_000_000L;   // answer is guaranteed <= 2 * 10^9
        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;
            if (count >= n) {
                high = mid;        // mid could be the answer, keep it
            } else {
                low = mid + 1;     // too few ugly numbers up to mid
            }
        }
        return (int) low;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;          // divide first to avoid overflow
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n");
        int n=sc.nextInt();
        System.out.println("Enter a");
        int a=sc.nextInt();
        System.out.println("Enter b");
        int b=sc.nextInt();
        System.out.println("Enter c");
        int c= sc.nextInt();
         Ugly_Number obj=new Ugly_Number();
        System.out.println(obj.nthUglyNumber(n,a,b,c));
    }
}
