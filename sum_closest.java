public class sum_closest {
    public static void main(String[] args) {
        int nums[]={-1,2,1,-4};
        int target=1;

        int k=3;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        int closest=sum;
        for(int i=k;i<nums.length;i++){
            sum-=nums[i-k];
            sum+=nums[i];

            if(Math.abs(sum-target)<Math.abs(closest-target)){
                closest=sum;
            }
            
        }
        System.out.println(closest);
    }
}
