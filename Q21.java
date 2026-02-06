public class Q21 {
    public static void main(String[] args) {
        int n = 9;
        int mid = Math.ceilDiv(n, 2);
        for(int i = 1; i <= mid; i++){ //upper half
            for(int j = 1; j <= i - 1; j++) //spaces
                System.out.print("  ");
            for(int j = i; j <= n - i + 1; j++) //number decreasing
                System.out.print(n - j + 1 + " ");
            System.out.println();
        }
        for(int i = 4; i >= 1; i--){ //lower half
            for(int j = 1; j < i; j++)//spaces
                System.out.print("  ");
            for(int j = i; j <= n - i + 1; j++) //number increasing
                System.out.print(j + " ");
            System.out.println();
        }
    }
}
