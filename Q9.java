
import java.util.*;
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();

        int dp = 0, ds = 0, total = 0;

        for (int i = 0; i < n; i++) {
            dp += m[i][i];
            ds += m[i][n-1-i];
        }

        total = dp + ds;
        if (n % 2 == 1) total -= m[n/2][n/2];

        System.out.println("Soma da diagonal principal: " + dp);
        System.out.println("Soma da diagonal secundaria: " + ds);
        System.out.println("Soma total das diagonais sem repetir o centro: " + total);
    }
} 