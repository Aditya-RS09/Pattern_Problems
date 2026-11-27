import java.util.*;
public class meidcal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt(); // rows
        int n = sc.nextInt(); // columns
        int arr[][]=new int [m][n];

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();
            }
             
        }
        int max=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            
            for(int j=0;j<arr[i].length;j++){
                sum+=arr[i][j];
                
            }
            if(sum>max){
                max=sum;
            }
             
        }
        System.out.println(max);

    }
}