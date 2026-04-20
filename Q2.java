import java.util.*;

public class Q2 {

    public static double media(double[] v) {
        double soma = 0;
        for (double x : v) soma += x;
        return soma / v.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] notas = new double[n];

        for (int i = 0; i < n; i++) notas[i] = sc.nextDouble();

        double maior = notas[0], menor = notas[0];
        int aprovados = 0;

        for (double n1 : notas) {
            if (n1 > maior) maior = n1;
            if (n1 < menor) menor = n1;
            if (n1 >= 7) aprovados++;
        }

        double m = media(notas);

        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        System.out.printf("Media da turma: %.2f\n", m);
        System.out.println("Quantidade de aprovados: " + aprovados);
    }
}
