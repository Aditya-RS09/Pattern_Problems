import java.util.*;
public class h_index {
    public static void main(String[] args) {
        int nums[]={3,0,6,1,5};
        Arrays.sort(nums);
        int count=0;
        int h=0;
        for(int i=1;i<nums.length-1;i++){
            if(nums[i]>=nums[h]){
                nums[h]=nums[i];
                count++;
            }
            
            
        }
        System.out.println(count);

    }
}
