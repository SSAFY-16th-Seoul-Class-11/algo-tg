import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
        
        int n = Integer.parseInt(br.readLine());
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        Deque<int[]> dq = new ArrayDeque<>();

        for(int i=0; i<n; i++) {
            int height = Integer.parseInt(st.nextToken());

            while(!dq.isEmpty() && dq.peekLast()[1] < height) {
                dq.pollLast();
            }

            if(dq.isEmpty()) {
                sb.append("0").append(" ");
            } else {
                sb.append(dq.peekLast()[0]).append(" ");
            }

            dq.offerLast(new int[]{i+1, height});
        }
        
		System.out.print(sb);
    }
}

