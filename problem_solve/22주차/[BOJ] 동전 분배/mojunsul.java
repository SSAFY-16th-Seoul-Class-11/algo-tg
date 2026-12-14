import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	static StringBuilder sb = new StringBuilder();
	static int N, total, target;
	static Coin[] coins;
	static int[][] dp; // 0: 미방문, 1: 가능, -1: 불가능

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		for (int i = 0; i < 3; i++) {
			readInput(br);
			sb.append(solve() ? 1 : 0).append("\n");
		}
		System.out.println(sb);
		br.close();
	}

	private static void readInput(BufferedReader br) throws IOException {
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		total = 0;
		coins = new Coin[N];
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			int coin = Integer.parseInt(st.nextToken());
			int cnt = Integer.parseInt(st.nextToken());
			coins[i] = new Coin(coin, cnt);
			total += coin * cnt;
		}
	}

	private static boolean solve() {
		if (total % 2 == 1) return false;

		target = total / 2;
		boolean[] dp = new boolean[target + 1];
		dp[0] = true;

		for (int i = 0; i < N; i++) {
			Coin coin = coins[i];

			// 역순 (중복 방지)
			for (int cur = target; cur >= 0; cur--) {
				if (!dp[cur]) continue;

				for (int k = 1; k <= coin.cnt; k++) {
					int next = cur + coin.val * k;
					if (next > target) break;
					dp[next] = true;
				}
			}
			if (dp[target]) return true;
		}

		return dp[target];
	}

	static class Coin {
		int val, cnt;

		public Coin(int val, int cnt) {
			this.val = val;
			this.cnt = cnt;
		}
	}
}
