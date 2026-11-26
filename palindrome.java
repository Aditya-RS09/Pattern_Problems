import java.util.*;
public class palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        boolean answer =isPalindrom(n);
        System.out.println(answer);
    
    }
static boolean isPalindrom(int n){
        int original=n;
        int reverse=0;

        while(n>0){
        int digit= n%10;
        reverse=reverse*10+digit;
        n=n/10;
         }

         if(original==reverse){
            return true;
         
        }else{
            return false;
        }
         
    }

        
    }
