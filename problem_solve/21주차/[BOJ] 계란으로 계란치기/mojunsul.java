import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	static int N, ans;
	static Egg[] eggs;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		readInput(br);
		ans = 0;
		solve(0);
		System.out.println(ans);
		br.close();
	}

	private static void readInput(BufferedReader br) throws IOException {
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		eggs = new Egg[N];

		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			int S = Integer.parseInt(st.nextToken());
			int W = Integer.parseInt(st.nextToken());
			eggs[i] = new Egg(S, W);
		}
	}

	private static void solve(int idx) {
		if(idx >= N) {
			int cnt = 0;
			for (Egg egg : eggs) {
				if(egg.durability <= 0) cnt++;
			}
			ans = Math.max(ans, cnt);
			return;
		}

		Egg cur = eggs[idx];
		if(cur.durability <= 0) {
			solve(idx + 1);
			return;
		}

		boolean flag = true;
		for (int i = 0; i < N; i++) {
			if(i == idx) continue;
			Egg target = eggs[i];
			if(target.durability <= 0) continue;
			flag = false;
			cur.hit(target);
			solve(idx + 1);
			cur.recovery(target);
		}
		if(flag) {
			solve(idx + 1);
		}
	}

	static class Egg {
		int durability, weight;

		public Egg(int durability, int weight) {
			this.durability = durability;
			this.weight = weight;
		}

		public void hit(Egg e) {
			e.durability -= this.weight;
			this.durability -= e.weight;
		}

		public void recovery(Egg e) {
			e.durability += this.weight;
			this.durability += e.weight;
		}
	}
}
