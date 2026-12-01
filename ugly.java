import java.util.*;
public class ugly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // find that number 
        int a = sc.nextInt();  // 2
        int b = sc.nextInt();  // 3
        int c = sc.nextInt();  // 5

        int count=0;
        int num=1;

        while(count<n){
            if(num%a==0 || num%b==0 || num%c==0){
                System.out.println(num);
                count++;
            }
            num++;
        }
    }
}