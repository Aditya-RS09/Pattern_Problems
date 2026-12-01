public class rotate_Array {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        int k=3;

        int new_arr[]=new int[arr.length];

        for(int i=k;i<arr.length;i++){
            new_arr[i]=arr[i-k];
        }
        
        for(int i=0;i<k;i++){
            new_arr[i]=arr[i+k+1];
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(new_arr[i]+ " ");
        }
    }
}
