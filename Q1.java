import java.util.Scanner;

public class Q1 {

    public static int soma(int[] v) {
        int total = 0;
        for (int i = 0; i < v.length; i++) {
            total += v[i];
        }
        return total;
    }

    public static double media(int total, int n) {
        return (double) total / n;
    }

    public static int acimaMedia(int[] v, double media) {
        int count = 0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] > media) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] consumo = new int[n];

        for (int i = 0; i < n; i++) {
            consumo[i] = sc.nextInt();
        }

        int total = soma(consumo);
        double media = media(total, n);
        int acima = acimaMedia(consumo, media);

        System.out.println("Consumo total: " + total);
        System.out.printf("Consumo medio: %.2f\n", media);
        System.out.println("Dias acima da media: " + acima);

        sc.close();
    }
}  

