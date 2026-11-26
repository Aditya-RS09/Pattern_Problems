import java.util.*;
public class reverse_except_0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

         int reverse=0;
         int sign =1;
         if(n<0){
            sign=-1;
         }
         n=Math.abs(n); //  negative -----> positive

        while(n>0){

            int digit=n%10;
            

            // if(digit==0){
            //     continue;
            // }
            reverse=reverse*10+digit; 
            n/=10;

        }
        reverse=reverse*sign;
         System.out.print(reverse);
    }
}