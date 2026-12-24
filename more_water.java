class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        
        int lp=0, rp=n-1, maxWater=0;

        while(lp<rp){
            int width=rp-lp;
            int hei=Math.min(height[lp],height[rp]);
            int currentContainer=width*hei;

            maxWater=Math.max(maxWater,currentContainer);


            if(height[lp]<height[rp]) lp++;
            else rp--;
        }
        return maxWater; 
    }
}