public class Q14 {
    public static void main(String[] args) {
        int n = 4;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n - i; j++) //spaces
                System.out.print("  ");
            for(int j = 1; j <= i; j++) //increasing number
                System.out.print(j + " ");
            for(int j = i - 1 ; j >= 1; j--) //decreasing number
                System.out.print(j + " ");
            System.out.println();
        }
    }
}
