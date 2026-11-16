public class l {
    public static void main(String[] args) {
        for(int i=1;i<=8;i+=2){
            for(int j=i;j<=9;j+=2){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
