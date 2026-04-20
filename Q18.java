
import java.util.*;
public class Q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();

        int count = 0, maior = Integer.MIN_VALUE, mi = 0, mj = 0;

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                int val = m[i][j];
                boolean pico = true;

                if (i > 0 && val <= m[i-1][j]) pico = false;
                if (i < l-1 && val <= m[i+1][j]) pico = false;
                if (j > 0 && val <= m[i][j-1]) pico = false;
                if (j < c-1 && val <= m[i][j+1]) pico = false;

                if (pico) {
                    count++;
                    if (val > maior) {
                        maior = val;
                        mi = i; mj = j;
                    }
                }
            }
        }

        System.out.println("Quantidade de pontos de pico: " + count);
        System.out.println("Posicao do maior ponto de pico: " + mi + " " + mj);
        System.out.println("Valor do maior ponto de pico: " + maior);
    }
}
