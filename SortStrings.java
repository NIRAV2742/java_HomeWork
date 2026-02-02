import java.util.Arrays;

class SortStrings {
    public static void main(String[] args) {
        // Check if arguments are passed
        if (args.length == 0) {
            System.out.println("Please provide some strings as command line arguments.");
            return;
        }

        // Sort the array alphabetically
        Arrays.sort(args);

        // Print sorted strings
        System.out.println("Strings in alphabetical order:");
        for (String str : args) {
            System.out.println(str);
        }
    }
}
