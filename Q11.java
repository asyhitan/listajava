import java.util.*;

public class Q11 {

    public static int[][] transposta(int[][] m, int l, int c) {
        int[][] t = new int[c][l];
        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++)
                t[j][i] = m[i][j];
        return t;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();

        int[][] t = transposta(m, l, c);

        System.out.println("Matriz transposta:");
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < l; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }
    }
}