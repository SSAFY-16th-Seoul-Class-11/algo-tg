import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n * 2; i++) {
            int num = i;

            if (i >= n) num = n * 2 - i - 1;

            for (int j = 0; j < n * 4 + 2; j++) {
                if (j == n * 2 - i - 1) sb.append("*");
                else if (j == n * 3 - num) sb.append("*");
                else if (j == n * 3 + 2 + num) sb.append("*");
                else sb.append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }
}