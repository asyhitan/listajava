import java.util.*;

public class Q14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        double somaTotal = 0;

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
                somaTotal += m[i][j];
            }

        int idxLinha = 0, idxColuna = 0;
        int maxLinha = Integer.MIN_VALUE, minColuna = Integer.MAX_VALUE;

        for (int i = 0; i < l; i++) {
            int soma = 0;
            for (int j = 0; j < c; j++) soma += m[i][j];
            if (soma > maxLinha) {
                maxLinha = soma;
                idxLinha = i;
            }
        }

        for (int j = 0; j < c; j++) {
            int soma = 0;
            for (int i = 0; i < l; i++) soma += m[i][j];
            if (soma < minColuna) {
                minColuna = soma;
                idxColuna = j;
            }
        }

        double media = somaTotal / (l * c);
        int count = 0;

        for (int[] linha : m)
            for (int val : linha)
                if (val > media) count++;

        System.out.println("Linha com maior soma: " + idxLinha);
        System.out.println("Coluna com menor soma: " + idxColuna);
        System.out.printf("Media geral: %.2f\n", media);
        System.out.println("Quantidade acima da media: " + count);
    }
}