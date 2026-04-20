
import java.util.*;
public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();

        int ref = 0;
        for (int j = 0; j < n; j++) ref += m[0][j];

        boolean ok = true;
        int erro = 0;

        for (int i = 0; i < n; i++) {
            int soma = 0;
            for (int j = 0; j < n; j++) soma += m[i][j];
            if (soma != ref) { ok = false; erro++; }
        }

        for (int j = 0; j < n; j++) {
            int soma = 0;
            for (int i = 0; i < n; i++) soma += m[i][j];
            if (soma != ref) { ok = false; erro++; }
        }

        int dp = 0, ds = 0;
        for (int i = 0; i < n; i++) {
            dp += m[i][i];
            ds += m[i][n-1-i];
        }

        if (dp != ref) { ok = false; erro++; }
        if (ds != ref) { ok = false; erro++; }

        if (ok) {
            System.out.println("Matriz consistente: sim");
            System.out.println("Valor comum das somas: " + ref);
        } else {
            System.out.println("Matriz consistente: nao");
            System.out.println("Quantidade de estruturas com soma diferente da primeira linha: " + erro);
        }
    }
}