import java.util.Scanner;

class DollarToRupee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input amount in USD
        System.out.print("Enter amount in US Dollars: ");
        double usd = sc.nextDouble();

        // Conversion rate
        double rate = 83.00;   // 1 USD = 83 INR

        // Convert to INR
        double inr = usd * rate;

        // Output
        System.out.println("Amount in Indian Rupees = ₹" + inr);
    }
}
