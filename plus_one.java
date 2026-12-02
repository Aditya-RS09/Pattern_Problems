public class plus_one {
    public static void main(String[] args) {
        int arr[]={1,2,3};
        
        int arr2[] = new int[arr.length + 1];
        arr[0] = 1;
        
        
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]!=9){
                arr[i]++;
                
            }
            arr[0]=1;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        
        
        
    }
}
