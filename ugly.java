import java.util.*;

public class ugly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // find that number
        int a = sc.nextInt(); // 2
        int b = sc.nextInt(); // 3
        int c = sc.nextInt(); // 5

        // int count=0;
        // int num=1;

        // while(count<n){
        // if(num%a==0 || num%b==0 || num%c==0){
        // System.out.println(num);
        // count++;
        // }
        // num++;
        // }

        // the value of last is given

        long starting = 1;
        long ending = 2000000000;

        while (starting < ending) {
            long mid = starting + (ending - starting) / 2; // sum formula

            long count = mid / a + mid / b + mid / c
                    - mid / lcm(a, b)
                    - mid / lcm(b, c)
                    - mid / lcm(a, c)
                    + mid / lcm(lcm(a, b), c);
            if (count < n) {
                starting = mid + 1;
            } else {
                ending = mid;
            }

        }
        System.out.println(starting);

    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static long lcm(long a, long b) {
        return ((a) / gcd(a, b)) * b;
    }
}