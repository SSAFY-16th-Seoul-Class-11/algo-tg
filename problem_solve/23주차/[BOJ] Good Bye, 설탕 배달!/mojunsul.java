import java.io.*;
import java.util.StringTokenizer;
;

public class Main {

	static StringBuilder sb = new StringBuilder();
	static int T, N;
	static long[][] stats, P;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		T = Integer.parseInt(br.readLine());

		for (int tc = 0; tc < T; tc++) {
			readInput(br);
			sb.append(solve() ? "YES\n" : "NO\n");
		}
		System.out.println(sb);
		br.close();
	}

	private static void readInput(BufferedReader br) throws IOException {
		N = Integer.parseInt(br.readLine());

		stats = new long[N][4];

		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			for (int j = 0; j < 4; j++) {
				stats[i][j] = Long.parseLong(st.nextToken());
			}
		}
	}

	private static boolean solve() {
		long[] S = new long[4];

		for (int i = 0; i < N; i++) {
			for (int j = 0; j < 3; j++) {
				if(stats[i][j] > S[j]) {
					S[3] += stats[i][j] - S[j];
					S[j] = stats[i][j];
				}
			}
			S[3]++;
			if(S[3] > stats[i][3]) {
				return false;
			}
		}

		return true;
	}
}
