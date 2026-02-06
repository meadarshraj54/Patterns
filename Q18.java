public class Q18 {
    public static void main(String[] args) {
        int n = 6, num = 1;
        for(int i = 1; i <=n; i++){
            int limit = (i <= 3) ? i : (i - 3);
            for(int j = 1; j <= limit ; j++){
                System.out.print(num++ + " ");
                if(num > 6) num = 1; 
            }    
            System.out.println();
        }
    }
}
