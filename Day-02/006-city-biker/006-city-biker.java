import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int altitude = 0;
        int highest = 0; // point 0 counts too

        for (int i = 0; i < n; i++) {
            altitude += sc.nextInt();
            highest = Math.max(highest, altitude);
        }

        System.out.println(highest);
        sc.close();
    }
}
