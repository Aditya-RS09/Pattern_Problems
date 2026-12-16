import java.util.*;
public class Kadans{
    public static void main(String[] args) {
        int nums[]={5,4,-1,7,8};
        int Finalmax=0;
        int sum=0;
        



        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            Finalmax= Math.max(sum,Finalmax);
            if(sum<0){
                sum=0;
            }
        }
        System.out.println(Finalmax);
        

    //     max=sum;
        
    //     for(int i=k;i<nums.length;i++){
    //         sum-=nums[i-k];
    //         sum+=nums[i];


    //         if(max<sum){
    //         max=sum;
    //     }
    // }

        
    // System.out.println(max);



    }
}