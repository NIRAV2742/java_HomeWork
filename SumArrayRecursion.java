import java.util.Scanner;

class SumArrayRecursion {

    // Recursive method to calculate sum
    static int findSum(int[] arr, int n) {
        // Base case
        if (n == 0) {
            return 0;
        }

        // Recursive call
        return arr[n - 1] + findSum(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 elements:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = findSum(arr, arr.length);

        System.out.println("Sum of array elements = " + sum);
    }
}
