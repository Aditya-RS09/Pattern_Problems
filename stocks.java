public class stocks {
    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
        int profit=0;
        int buy=arr[0];

        for(int i=0;i<arr.length;i++){
            int curr_profit=arr[i]-buy;
            if(curr_profit>profit){
                profit=curr_profit;
            }
            if(arr[i]<buy){
                buy=arr[i];
            }
        }
        System.out.println(profit);
    }
}
