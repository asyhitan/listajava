
import java.util.*;
public class Q17 {
    public static int maxSubArray(int[] arr) {
        int max = arr[0], atual = arr[0];
        for (int i = 1; i < arr.length; i++) {
            atual = Math.max(arr[i], atual + arr[i]);
            max = Math.max(max, atual);
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();

        int maxLinha = Integer.MIN_VALUE, idxL = 0;
        int maxCol = Integer.MIN_VALUE, idxC = 0;

        for (int i = 0; i < l; i++) {
            int val = maxSubArray(m[i]);
            if (val > maxLinha) {
                maxLinha = val;
                idxL = i;
            }
        }

        for (int j = 0; j < c; j++) {
            int[] col = new int[l];
            for (int i = 0; i < l; i++) col[i] = m[i][j];
            int val = maxSubArray(col);
            if (val > maxCol) {
                maxCol = val;
                idxC = j;
            }
        }

        System.out.println("Maior soma contigua em linha: " + maxLinha);
        System.out.println("Linha da maior soma contigua: " + idxL);
        System.out.println("Maior soma contigua em coluna: " + maxCol);
        System.out.println("Coluna da maior soma contigua: " + idxC);
    }
}