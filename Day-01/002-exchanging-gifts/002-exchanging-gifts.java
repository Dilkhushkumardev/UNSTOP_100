import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] given = new int[n + 1];
        int[] received = new int[n + 1];

        for (int i = 0; i < m; i++) {
            int giver = sc.nextInt();
            int receiver = sc.nextInt();
            given[giver]++;
            received[receiver]++;
        }

        int youngest = -1;
        for (int i = 1; i <= n; i++) {
            if (received[i] == n - 1 && given[i] == 0) {
                youngest = i;
                break;
            }
        }

        System.out.println(youngest);
        sc.close();
    }
}
