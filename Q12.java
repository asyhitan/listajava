import java.util.*;

public class Q12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt(), c = sc.nextInt();
        int[] v = new int[l * c];

        for (int i = 0; i < l * c; i++) {
            v[i] = sc.nextInt();
        }

        int r = sc.nextInt(), s = sc.nextInt();

        if (r * s != v.length) {
            System.out.println("Reorganizacao impossivel");
            return;
        }

        System.out.println("Matriz reorganizada:");
        int k = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < s; j++) {
                System.out.print(v[k++] + " ");
            }
            System.out.println();
        }
    }
}