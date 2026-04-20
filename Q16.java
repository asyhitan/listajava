import java.util.*;

public class Q16 {

    public static boolean simetrica(int[][] m, int n) {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (m[i][j] != m[j][i]) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();

        int[] saidas = new int[n], chegadas = new int[n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                saidas[i] += m[i][j];
                chegadas[j] += m[i][j];
            }

        int idx = 0, maiorDif = 0;

        for (int i = 0; i < n; i++) {
            int dif = Math.abs(saidas[i] - chegadas[i]);
            if (dif > maiorDif) {
                maiorDif = dif;
                idx = i;
            }
        }

        for (int i = 0; i < n; i++)
            System.out.println("Saidas do terminal " + i + ": " + saidas[i]);

        for (int i = 0; i < n; i++)
            System.out.println("Chegadas no terminal " + i + ": " + chegadas[i]);

        System.out.println("Terminal com maior diferenca absoluta entre saidas e chegadas: " + idx);
        System.out.println("Matriz simetrica: " + (simetrica(m, n) ? "sim" : "nao"));
    }
}