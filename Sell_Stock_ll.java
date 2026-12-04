public class Sell_Stock_ll {
    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
        int t_p=0;
        

        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[i-1]){
                int profit=arr[i]-arr[i-1];
                t_p+=profit;
            }
            
        }
        System.out.println(t_p);
    }
}
