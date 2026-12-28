import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNext()) return;
            String components = sc.next();

            // Mark allowed components
            boolean[] allowed = new boolean[256];
            for (int i = 0; i < components.length(); i++) {
                allowed[components.charAt(i)] = true;
            }

            int n = sc.nextInt();
            int consistentCount = 0;

            for (int i = 0; i < n; i++) {
                String model = sc.next();
                boolean isConsistent = true;

                for (int j = 0; j < model.length(); j++) {
                    if (!allowed[model.charAt(j)]) {
                        isConsistent = false;
                        break;
                    }
                }

                if (isConsistent) {
                    consistentCount++;
                }
            }

            System.out.println(consistentCount);
        }
    }
}
