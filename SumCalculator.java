class SumCalculator {

    // Method to calculate sum using varargs
    int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        SumCalculator calc = new SumCalculator();

        // Using varargs with different number of arguments
        int sum1 = calc.sum(10, 20);
        int sum2 = calc.sum(5, 15, 25);
        int sum3 = calc.sum(1, 2, 3, 4, 5);

        System.out.println("Sum of 2 numbers: " + sum1);
        System.out.println("Sum of 3 numbers: " + sum2);
        System.out.println("Sum of 5 numbers: " + sum3);
    }
}
