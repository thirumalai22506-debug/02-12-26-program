
import java.util.Scanner;

class LeftRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of elements n :");
        int n = sc.nextInt();
        System.out.println("Enter no of positions to rotate d:" ) ;
        int d = sc.nextInt();

        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < d; i++) {

            int first = a[0];

            for (int j = 0; j < n - 1; j++) {
                a[j] = a[j + 1];
            }

            a[n - 1] = first;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
