public class monotonic {
    public static void main(String[] args) {
        int arr[]={2,1,3};

        for(int i=0;i<arr.length-2;i++){
            for(int j=1;j<arr.length-1;j++)
                if(arr[i]<arr[j]){
                    System.out.println("True Increase");
                    break;
                }else if(arr[i]>=arr[j]){
                    System.out.println("True Decrease");
                    break;
                }else{
                    System.out.println("False");
                    break;
                }
            
        }
    }
}
