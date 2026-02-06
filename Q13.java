public class Q13 {
    public static void main(String[] args) {
        int n = 4;
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++) {
            a[i][0] = a[i][i] = 1; //1st and last cell of each row 
            for (int j = 1; j < i; j++) {
                a[i][j] = a[i - 1][j - 1] + a[i - 1][j];
            }
        }
        for (int i = 0; i < n; i++) { //printing
            for (int j = 0; j <= i; j++)
                System.out.print(a[i][j] + "   ");

            System.out.println();
        }
    }
}
