public class bb {
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){
            for(int j=i;j<=4;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                if(j==1 || j==i){
                    System.out.print(i+" ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
            
        }
        for(int i=1;i<=3;i++){
            for(int j=0;j<=i;j++){
                System.out.print(" ");
            }
            for(int j=i;j<=3;j++){
                if(j==i || j==3)
                {
                    System.out.print((4-i)+" ");
                }else{
                    System.out.print("  ");
                }
            }
            
            System.out.println();
            
        }
    }
}


