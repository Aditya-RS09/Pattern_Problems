public class single_element {
    public static void main(String[] args) {
        int nums[]={1,1,2,3,3,4,4,8,8};

        int start=0;
        int end=nums.length-1;

        while(start<=end){
            int mid=start+(end-start)/2;
            //if the array size is 1
            if(nums.length==1){
                System.out.println(nums[0]);
            }
            if(mid==0 && nums[mid]!=nums[mid+1]){
                System.out.println(nums[mid]);
            }
            if(mid==nums.length-1 && nums[mid]!=nums[mid-1]){
                System.out.println(nums[mid]);
            }

            if(nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1]){
                System.out.println(nums[mid]);
            }

            if(mid%2==0){
               if(nums[mid]==nums[mid+1]){  // this is for even array
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }else{
                
                if(nums[mid]==nums[mid-1]){  // this is for odd array
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
    
        }
        
        
    }
}
