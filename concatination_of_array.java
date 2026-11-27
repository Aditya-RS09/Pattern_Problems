import java.util.*;
public class concatination_of_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        // result saving 
        int result[]=new int[n+n];

        for(int i=0;i<arr.length;i++){
            result[i]=arr[i];
            result[i+n]=arr[i];
            
        }

        for(int i=0;i<result.length;i++){
            System.out.println(result[i]+" ");
        }
        
    }
}