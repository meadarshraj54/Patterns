public class Q22 {
    public static void main(String[] args) {
        int n = 9;
        int mid = Math.ceilDiv(n, 2);
        for(int i = 1; i <= mid; i++){ //upper half
            for(int j = 1; j <= i - 1; j++) //spaces
                System.out.print("  ");
            for(int j = i; j <= n - i + 1; j++) //char decreasing
                System.out.print((char)('A' + n - j)  + " ");
            System.out.println();
        }
        for(int i = 4; i >= 1; i--){ //lower half
            for(int j = 1; j < i; j++)//spaces
                System.out.print("  ");
            for(int j = i; j <= n - i + 1; j++) //char increasing
                System.out.print((char)('A' + j - 1) + " ");
            System.out.println();
        }
    }
}
