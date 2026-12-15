public class missing {
    public static void main(String[] args) {
        int nums[]={3,0,1};

        int originalsum=nums.length*(nums.length+1)/2;
       int givensum=0;

       for(int i=0;i<nums.length;i++){
        givensum+=nums[i];
       } 

       

       System.out.println(givensum);
       System.out.println(originalsum-givensum);

    
    }
}
