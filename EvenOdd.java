
import java.util.Scanner;

class EvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, even = 0, odd = 0;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even elements count = " + even);
        System.out.println("Odd elements count = " + odd);

        sc.close();
    }
}

