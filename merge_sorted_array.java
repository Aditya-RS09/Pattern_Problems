
import java.util.*;
public class merge_sorted_array {
    public static void main(String[] args) {
        int arr[]={1,2,3,0,0,0}, m=3;
        int arr2[]={2,5,6}, n=3;

        for(int i=m;i<arr.length;i++){
            arr[i]=arr2[i-m];
        }
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print((arr[i])+" ");
        }
    }
}
