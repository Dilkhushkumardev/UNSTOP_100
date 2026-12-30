import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) return;

            int q = Integer.parseInt(firstLine.trim());

            // Stores chocolate type -> available quantity
            Map<String, Long> stock = new HashMap<>();
            StringBuilder output = new StringBuilder();

            for (int i = 0; i < q; i++) {
                String line = br.readLine();
                while (line != null && line.trim().isEmpty()) {
                    line = br.readLine();
                }
                if (line == null) break;

                StringTokenizer st = new StringTokenizer(line);
                int type = Integer.parseInt(st.nextToken());
                String chocolate = st.nextToken();
                long quantity = Long.parseLong(st.nextToken());

                if (type == 1) {
                    // Add chocolate to stock
                    stock.put(chocolate, stock.getOrDefault(chocolate, 0L) + quantity);
                } else if (type == 2) {
                    // Sell chocolate to customer
                    long available = stock.getOrDefault(chocolate, 0L);
                    long sold = Math.min(available, quantity);

                    output.append(sold).append("\n");
                    stock.put(chocolate, available - sold);
                }
            }

            System.out.print(output.toString());
        }
    }
}
