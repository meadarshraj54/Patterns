class Q8{
    public static void main(String[] args) {
        int n = 4;
        for(int i = 1; i <= n; i++){ //upper half
            for(int j = 1; j <= n - i; j++) // spaces
                System.out.print("  ");
            for(int j = 1; j <= 2 * i - 1; j++) //stars
                System.out.print("* ");
            System.out.println();
        }
        for(int i = 2; i <= n; i++){ //lower half 
            for(int j = 1; j <= i - 1; j++) // spaces
                System.out.print("  ");
            for(int j = 1; j <= 2 * (n - i + 1) - 1; j++) //stars
                System.out.print("* ");
            System.out.println();
        }
    }
}