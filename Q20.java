
import java.util.*;
public class Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();

        int k = sc.nextInt();

        int maxSeq = 0, linha = 0, ini = 0, fim = 0;

        for (int i = 0; i < l; i++) {
            int atual = 0, start = 0;
            for (int j = 0; j < c; j++) {
                if (m[i][j] > k) {
                    if (atual == 0) start = j;
                    atual++;
                    if (atual > maxSeq) {
                        maxSeq = atual;
                        linha = i;
                        ini = start;
                        fim = j;
                    }
                } else {
                    atual = 0;
                }
            }
        }

        System.out.println("Maior sequencia acima de " + k + ": " + maxSeq);
        System.out.println("Linha da sequencia: " + linha);
        System.out.println("Indice inicial: " + ini);
        System.out.println("Indice final: " + fim);
    }
}