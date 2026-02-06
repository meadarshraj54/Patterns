public class Q12 {
    public static void main(String[] args) {
        int n = 5;
        int mid = (n + 1) / 2;
        for (int i = 1; i <= mid; i++) { // Upper half         
            for (int s = 1; s < i; s++) // spaces
                System.out.print("  ");
            for (int j = 1; j <= 2 * (mid - i) + 1; j++)  // stars
                System.out.print("* ");          
            System.out.println();
        }
        for (int i = mid - 1; i >= 1; i--){ // Lower half
            for (int s = 1; s < i; s++) // spaces
                System.out.print("  ");    
            for (int j = 1; j <= 2 * (mid - i) + 1; j++) // stars
                System.out.print("* ");
            System.out.println();
        }
    }
}
