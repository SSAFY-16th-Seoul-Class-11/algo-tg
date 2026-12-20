import java.io.*;
import java.util.*;

class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());

        while (T > 0) {
            int N = Integer.parseInt(br.readLine());

            long mxA = 0;
            long mxB = 0;
            long mxC = 0;
            String answer = "YES";

            for (int i = 1; i <= N; i++) {
                st = new StringTokenizer(br.readLine());

                mxA = Math.max(mxA, Long.parseLong(st.nextToken()));
                mxB = Math.max(mxB, Long.parseLong(st.nextToken()));
                mxC = Math.max(mxC, Long.parseLong(st.nextToken()));
                long p = Long.parseLong(st.nextToken());

                // i번 문제까지 푸는 데 필요한 최소 일수 = 능력치를 올린 날 + 문제를 푼 날
                if (mxA + mxB + mxC + i > p) {
                    answer = "NO";
                }
            }

            sb.append(answer).append("\n");
            T--;
        }

        System.out.print(sb);
    }
}
