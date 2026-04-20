import java.util.*;

public class Q13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        int soma = 0, maior = Integer.MIN_VALUE;

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
                soma += m[i][j];
                if (m[i][j] > maior) maior = m[i][j];
            }

        int k = sc.nextInt();
        int count = 0;

        for (int[] linha : m)
            for (int val : linha)
                if (val > k) count++;

        double media = (double) soma / (l * c);

        System.out.printf("Media dos elementos: %.2f\n", media);
        System.out.println("Maior elemento: " + maior);
        System.out.println("Quantidade acima de " + k + ": " + count);
    }
}