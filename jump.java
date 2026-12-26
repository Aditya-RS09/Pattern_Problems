public class jump {
    public static void main(String[] args) {
        int nums[]={2,3,1,1,4};
        int maxReach=0;

        for(int i=0;i<nums.length;i++){
            
            if(i>maxReach){
                break;
            }
            maxReach=Math.max(maxReach, i+nums[i]);

            
        }

        if(maxReach>=nums.length-1){
                System.out.println(true);
            }else{
                System.out.println(false);
            }
    }
}
