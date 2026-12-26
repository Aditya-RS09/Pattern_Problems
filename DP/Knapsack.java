package DP;

public class Knapsack {
    public static void main(String[] args) {
        int nums[]={2,3,1,1,4};
        for(int i=0;i<nums.length;i++){
            int index=0;
            index+=nums[i];

            if(index==nums.length){
                System.out.println(true);
            }else{
                System.out.println(false);
            }
        }
        
    }
}
