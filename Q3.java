import java.util.*;

public class Q3 {

    public static double[] reajuste(double[] v, int p) {
        double[] novo = new double[v.length];
        for (int i = 0; i < v.length; i++) {
            novo[i] = v[i] * (1 + p / 100.0);
        }
        return novo;
    }

    public static double soma(double[] v) {
        double s = 0;
        for (double x : v) s += x;
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] precos = new double[n];

        for (int i = 0; i < n; i++) precos[i] = sc.nextDouble();

        int p = sc.nextInt();

        double[] novos = reajuste(precos, p);

        System.out.println("Novos precos:");
        for (double x : novos) System.out.printf("%.2f ", x);

        System.out.println("\nTotal antes do reajuste: " + soma(precos));
        System.out.println("Total depois do reajuste: " + soma(novos));
    }
}