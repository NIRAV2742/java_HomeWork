import java.util.Scanner;

class MaxArrayRecursion {

    // Recursive method to find maximum
    static int findMax(int[] arr, int n) {
        // Base case: only one element
        if (n == 1) {
            return arr[0];
        }

        // Recursive call
        int max = findMax(arr, n - 1);

        // Compare last element with max of remaining array
        return Math.max(arr[n - 1], max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 elements:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int max = findMax(arr, arr.length);

        System.out.println("Maximum element in array = " + max);
    }
}
