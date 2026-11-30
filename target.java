public class target {
    public static void main(String[] args) {
         int[] arr = {1,3,5,6};
         int target=5;

         for(int i=0;i<arr.length;i++){
            if(target==arr[i]){
                System.out.println(i);
            }
         }
    }
}
