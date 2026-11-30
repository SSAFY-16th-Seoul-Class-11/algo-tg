import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            int N = Integer.parseInt(br.readLine());

            if (N == 0) break;

            int sum = Integer.parseInt(br.readLine());
            int max = sum;

            for (int i = 1; i < N; i++) {
                int p = Integer.parseInt(br.readLine());

                sum = Math.max(p, sum + p);
                max = Math.max(max, sum);
            }

            sb.append(max).append('\n');
        }

        System.out.print(sb);
    }
}
