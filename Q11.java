public class Q11 {
    public static void main(String[] args) {
        int n = 5;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= 3; j++){
                if(i != Math.ceilDiv(n, 2)){
                    if(j == 1 || j == 3) System.out.print("* ");
                    else System.out.print("  ");
                }else{
                    if(j != 2) System.out.print("  ");
                    if(j == 2) System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
