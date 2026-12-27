import java.util.Scanner;

class Main {

    public static String determineColor(String s) {
        char colChar = s.charAt(0); // 'a' to 'h'
        char rowChar = s.charAt(1); // '1' to '8'

        // Convert column letter to number: a=1, b=2, ..., h=8
        int col = colChar - 'a' + 1;
        // Convert row character to integer
        int row = rowChar - '0';

        // The sum parity decides the color
        int sum = col + row;

        if (sum % 2 == 0) {
            return "Black";
        } else {
            return "White";
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String s = scanner.nextLine().trim();
            System.out.println(determineColor(s));
        }
    }
}
