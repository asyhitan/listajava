
import java.util.*;
public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] v = new int[n];

        for (int i = 0; i < n; i++) v[i] = sc.nextInt();

        int max = v[0], min = v[0], maiorDif = 0;

        for (int i = 0; i < n; i++) {
            if (v[i] > max) max = v[i];
            if (v[i] < min) min = v[i];
            if (i > 0 && v[i] - v[i - 1] > maiorDif)
                maiorDif = v[i] - v[i - 1];
        }

        System.out.println("Maior producao: " + max);
        System.out.println("Menor producao: " + min);
        System.out.println("Maior crescimento consecutivo: " + maiorDif);
    }
}