//This is the flow diagram to understand this problem question. 
/*
| Row | Index 0 | Index 1 | Index 2 | Index 3 | Index 4 |
|-----|---------|---------|---------|---------|---------|
| 0   | 1       |         |         |
| 1   | 1       | 1       |         |  
| 2   | 1       | 2       | 1       |         |
| 3   | 1       | 3       | 3       | 1       | 
| 4   | 1       | 4       | 6       | 4       | 1       | 
*/


public class x {
    public static void main(String[] args) {
        
        int n=5;
        int [][]arr=new int[n][n];


        for(int i=0;i<=n;i++){
            for(int s=1;s<=n-i;s++){
                System.out.print("  ");
            }
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    arr[i][j]=1;
                }else{
                    arr[i][j]= arr[i-1][j-1] + arr[i-1][j];
                }
                System.out.print(arr[i][j] +"   ");
            }
            System.out.println();
        }
    }
}
