import java.util.*;
public class shuff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int [2*n];

        for(int i=0;i<arr.length;i++){            // taking and storing in an array
            arr[i]=sc.nextInt();
        }

        int num=sc.nextInt(); 
        // now creating new array to store the values 

        int new_arr[]=new int[2*n]; // same size of input arr

        for(int i=0;i<num;i++){
            new_arr[2*i]=arr[i];
            
            new_arr[i*2+1]=arr[n+i];
        
        }
        for(int i=0;i<new_arr.length;i++){
            System.out.println(new_arr[i]);
        }
    }
}