import java.util.*;
public class duplicate{
    public static void main(String[] args) {
        int nums[]={1,3,4,2,2};
        Arrays.sort(nums);
        int start=0;
        int end=nums.length-1;

        while(start<end){
            int mid=start+(end-start)/2;

            if(nums.length==1){
                System.out.println(nums[0]);
            }

            
            if(nums[mid]==nums.length-1 && nums[mid]==nums[mid-1]){
                System.out.println(nums[mid]);
            }

            if(nums[mid]==nums[mid-1] && nums[mid]==nums[mid+1]){
                System.out.println(nums[mid]);
            }


            if(mid%2==0){
                if(nums[mid]!=nums[mid+1]){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
            else{
                if(nums[mid]!=nums[mid-1]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }

        }
    }
}