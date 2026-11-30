import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] blackholes = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            blackholes[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(blackholes);
        
        int answer = 0;
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            
            int idx = Arrays.binarySearch(blackholes, a);
            idx = -idx - 1;

            int dist = Integer.MAX_VALUE;

            if (idx > 0) {
                dist = Math.min(dist, a - blackholes[idx - 1]);
            }

            if (idx < N) {
                dist = Math.min(dist, blackholes[idx] - a);
            }

            answer = Math.max(answer, dist * w);
        }

        System.out.println(answer);
    }
}
