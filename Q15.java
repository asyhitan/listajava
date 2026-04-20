import java.util.*;

public class Q15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        boolean diagZero = true;
        int maior = Integer.MIN_VALUE, mi = 0, mj = 0;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                m[i][j] = sc.nextInt();
                if (i == j && m[i][j] != 0) diagZero = false;
                if (i != j && m[i][j] > maior) {
                    maior = m[i][j];
                    mi = i; mj = j;
                }
            }

        int menorSoma = Integer.MAX_VALUE, idx = 0;

        for (int i = 0; i < n; i++) {
            int soma = 0;
            for (int j = 0; j < n; j++) soma += m[i][j];
            if (soma < menorSoma) {
                menorSoma = soma;
                idx = i;
            }
        }

        System.out.println("Diagonal principal com zeros: " + (diagZero ? "sim" : "nao"));
        System.out.println("Maior valor fora da diagonal: " + maior + " (" + mi + "," + mj + ")");
        System.out.println("Linha com menor soma: " + idx);
    }
}