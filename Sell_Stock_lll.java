public class Sell_Stock_lll {
    public static void main(String[] args) {
        int prices[]={3,3,5,0,0,3,1,4};
        int buyprice=0;
        int sellprice=0;
        boolean brought=false;

        int t_p=0;
        for(int i=0;i<prices.length-1;i++){
              if(!brought && prices[i]<prices[i+1] ){
                buyprice=prices[i];
                brought=true;
              } 
              if(brought && prices[i]>prices[i+1]){
                sellprice=prices[i];    
                t_p+=sellprice-buyprice;
                brought=false;
              }
            }
            if(brought){
                t_p+=prices[prices.length-1]-buyprice;
            }
            System.out.println(t_p);
        }
    }

