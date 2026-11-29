import java.io.*;
import java.util.*;

class Main {
    static int N, M;
    static int[] blackHole;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        blackHole = new int[N];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            blackHole[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(blackHole);

        int answer = 0;

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            int dist = binarySearch(a);
            
            answer = Math.max(answer, dist * w);
        }

        System.out.println(answer);
    }

    static int binarySearch(int target) {
        int left = 0;
        int right = N - 1;
        int dist = Integer.MAX_VALUE;

        while (left <= right) {
            int mid = (left + right) / 2;

            dist = Math.min(dist, Math.abs(blackHole[mid] - target));

            if (blackHole[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return dist;
    }
}