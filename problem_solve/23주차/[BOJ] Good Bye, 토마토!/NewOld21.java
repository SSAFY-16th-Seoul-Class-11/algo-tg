import java.io.*;
import java.util.*;

class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        int[][] dish = new int[N][3];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            dish[i][0] = Integer.parseInt(st.nextToken());
            dish[i][1] = Integer.parseInt(st.nextToken());
            dish[i][2] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(dish, (o1, o2) -> Integer.compare(o1[0], o2[0]));

        int answer = 0;
        int mxB = 0;
        int idx = 0;

        for (int i = N - 1; i >= 0; i--) {
            int remain = D - dish[i][0];

            while (idx < N && dish[idx][0] <= remain) {
                mxB = Math.max(mxB, dish[idx][2]);
                idx++;
            }

            answer = Math.max(answer, dish[i][1] + dish[i][2]);

            if (idx > 0) {
                answer = Math.max(answer, dish[i][1] + mxB);
            }
        }

        System.out.println(answer);
    }
}
