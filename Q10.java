class Q10 {
    public static void main(String[] args) {
        int n = 3;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n * n; j++){
                if(i == j || i + j == 6 || i + j == 10 || j == i + 4)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}