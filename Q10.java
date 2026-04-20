
import java.util.*;
public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[l][c];

        for (int i = 0; i < l; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();

        int maxL = 0, maxC = 0;
        int idxL = 0, idxC = 0;

        for (int i = 0; i < l; i++) {
            int soma = 0;
            for (int j = 0; j < c; j++) soma += m[i][j];
            System.out.println("Soma da linha " + i + ": " + soma);
            if (soma > maxL) { maxL = soma; idxL = i; }
        }

        for (int j = 0; j < c; j++) {
            int soma = 0;
            for (int i = 0; i < l; i++) soma += m[i][j];
            System.out.println("Soma da coluna " + j + ": " + soma);
            if (soma > maxC) { maxC = soma; idxC = j; }
        }

        System.out.println("Linha com maior soma: " + idxL);
        System.out.println("Coluna com maior soma: " + idxC);
    }
}