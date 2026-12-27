import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            sc.nextLine(); // newline consume karo

            String[] arr = new String[n];
            Map<String, Integer> freq = new HashMap<>();

            // Step 1: Strings read karo aur frequency count karo
            for (int i = 0; i < n; i++) {
                String s = sc.nextLine().trim();
                arr[i] = s;
                freq.put(s, freq.getOrDefault(s, 0) + 1);
            }

            int k = sc.nextInt();

            // Step 2: Original order mein k-th distinct string find karo
            int count = 0;
            for (String s : arr) {
                if (freq.get(s) == 1) {
                    count++;
                    if (count == k) {
                        System.out.println(s);
                        return;
                    }
                }
            }

            // Agar k distinct strings nahi hain
            System.out.println(-1);
        }
    }
}
