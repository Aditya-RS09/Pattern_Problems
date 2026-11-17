public class aa {
    public static void main(String[] args) {
        for(int i=1;i<=9;i+=2){
            for(int j=i;j<=9;j+=2){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                if( j==1 || j==i){
                System.out.print((char)('A'));
            }
                else if(j==2||j==i-1){
                    System.out.print((char)('B'));
                }
                else if(j==3||j==i-2){
                    System.out.print((char)('C'));
                }
                else if(j==4||j==i-3){
                    System.out.print((char)('D'));
                }
                
            else{
                System.out.print("E");
            }




        }
            System.out.println();
        }
    }
}
