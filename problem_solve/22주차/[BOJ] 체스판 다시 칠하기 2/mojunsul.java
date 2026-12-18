import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int[][] prefix = new int[n + 1][m + 1];
        int tmp;
        boolean flag = true;
        for (int i = 1; i <= n; i++) {
            String[] input = br.readLine().split("");
            tmp = 0;
            for (int j = 1; j <= m; j++) {
                if (input[j - 1].equals("B") == flag) {
                    tmp++;
                }
                flag = !flag;
                prefix[i][j] = prefix[i - 1][j] + tmp;
            }
            if (m % 2 == 0) {
                flag = !flag;
            }
        }

        int min = Integer.MAX_VALUE;
        for (int i = k; i <= n; i++) {
            for (int j = k; j <= m; j++) {
                tmp = prefix[i][j] - prefix[i][j-k] - prefix[i-k][j] + prefix[i - k][j - k];
                tmp = Math.min(tmp, k*k - tmp);
                min = Math.min(min, tmp);
            }
        }
        System.out.println(min);
    }
}
