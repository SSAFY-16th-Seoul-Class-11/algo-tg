import java.io.*;
import java.util.*;

class Main {
    
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            int N = Integer.parseInt(br.readLine());

            if (N == 0) break;

            long sum = 0;
            long answer = Long.MIN_VALUE;

            for (int i = 0; i < N; i++) {
                int p = Integer.parseInt(br.readLine());

                sum = Math.max(sum + p, p);

                answer = Math.max(answer, sum);
            }

            sb.append(answer).append("\n");
        }

        System.out.print(sb);
    }
}