public class binary_search {
    public static void main(String[] args) {
        int arr[]={ 1, 3, 5, 7, 12, 13, 15};
        int target=13;
        int starting=0, ending=arr.length-1;

        while(starting<=ending){
            int mid= starting+ (ending-starting) / 2;  // this is fomrula fo sum of n numbers
            if(arr[mid]<target){
                starting=mid+1;
            }else if(arr[mid]>target){
                ending=mid-1;
            }
            else{
                System.out.println(mid);
                break;
            }
        }
    }
}
