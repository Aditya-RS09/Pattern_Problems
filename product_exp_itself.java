public class product_exp_itself {
    public static void main(String[] args) {
        int nums[]={1,2,3,4};
        int leftpro=1;
        int rigthpro=1;
        int result[]=new int[nums.length];

        for(int i=0;i<nums.length;i++){
            result[i]=leftpro;
            leftpro*=nums[i];
            
        }

        for(int i=result.length-1;i>=0;i--){
            result[i]*=rigthpro;
            rigthpro*=nums[i];
            System.out.println(result[i]);
        }

        

        
            
        
        
    }
}
