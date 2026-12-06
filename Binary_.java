import java.util.*;;

public class Binary_ {
    public static void main(String[] args) {
        int nums[]={4,5,6,7,0,1,2};
        int target=7;
        Arrays.sort(nums);

        int start=0;
        int end=nums.length-1;

        while(start<=end){
            int mid=start+(end-start)/2;

            if(nums[mid]<target){
                start=mid+1;
            }
            else if(nums[mid] >target){
                end=mid-1;
            }else{
                System.out.println(mid);
                break;
            }
        }

        // for(int i=0;i<nums.length;i++){
        //     System.out.println(nums[i]);
        // }
        
    }
}
