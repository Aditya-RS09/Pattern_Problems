public class Kadans{
    public static void main(String[] args) {
        int nums[]={5,4,-1,7,8};
        int max=0;
        int sum=0;
        int k=4;

        for(int i=0;i<4;i++){
            sum+=nums[i];
        }
        

        max=sum;
        
        for(int i=k;i<nums.length;i++){
            sum-=nums[i-k];
            sum+=nums[i];


            if(max<sum){
            max=sum;
        }
    }

        
    System.out.println(max);

    }
}