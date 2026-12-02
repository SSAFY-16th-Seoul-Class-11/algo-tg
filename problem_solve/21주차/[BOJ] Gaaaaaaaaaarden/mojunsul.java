import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

	static final int[] dr = {0, 0, 1, -1};
	static final int[] dc = {1, -1, 0, 0};

	static final int WATER = 0, GROUND = 1, GROWTH = 2, GREEN = 3, RED = 4, FLOWER = 5;

	static int N, M, G, R, size, ans;
	static int[][] input, map, time;

	static Deque<int[]> picked = new ArrayDeque<>(); // {r, c, color}

	public static void main(String[] args) throws IOException {
		readInput();
		solve();
		System.out.println(ans);
	}

	private static void readInput() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		G = Integer.parseInt(st.nextToken());
		R = Integer.parseInt(st.nextToken());

		input = new int[N][M];

		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < M; j++) {
				input[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		br.close();
	}

	private static void solve() {
		size = N * M;
		ans = 0;
		map = new int[N][M];
		time = new int[N][M];
		comb(0, 0, 0);
	}

	private static void comb(int idx, int green, int red) {
		if(green == G && red == R) {
			simulate();
			return;
		}
		for (int i = idx; i < size; i++) {
			int r = i / M;
			int c = i % M;
			if(input[r][c] != GROWTH) continue;
			if(green < G) {
				picked.addLast(new int[]{r, c, GREEN});
				comb(i + 1, green + 1, red);
				picked.pollLast();
			}
			if(red < R) {
				picked.addLast(new int[]{r, c, RED});
				comb(i + 1, green, red + 1);
				picked.pollLast();
			}
		}
	}

	private static void simulate() {
		int cnt = 0;
		for (int i = 0; i < N; i++) {
			map[i] = input[i].clone();
		}
		for (int i = 0; i < N; i++) {
			java.util.Arrays.fill(time[i], -1);
		}

		Queue<int[]> queue = new ArrayDeque<>();
		for (int[] p : picked) {
			map[p[0]][p[1]] = p[2];
			time[p[0]][p[1]] = 0;
			queue.offer(new int[]{p[0], p[1]});
		}

		while(!queue.isEmpty()){
			int[] cur = queue.poll();
			int r = cur[0];
			int c = cur[1];
			if(map[r][c] == FLOWER) continue;

			int color = map[r][c];
			int nt = time[r][c] + 1;

			for (int d = 0; d < 4; d++) {
				int nr = r + dr[d];
				int nc = c + dc[d];
				if(!isIn(nr, nc)) continue;

				if(map[nr][nc] == GROUND || map[nr][nc] == GROWTH) {
					map[nr][nc] = color;
					time[nr][nc] = nt;
					queue.offer(new int[]{nr, nc});
				}
				else if((map[nr][nc] == GREEN || map[nr][nc] == RED)
					&& map[nr][nc] != color && time[nr][nc] == nt) {
					map[nr][nc] = FLOWER;
					cnt++;
				}
			}
		}

		ans = Math.max(ans, cnt);
	}

	private static boolean isIn(int r, int c) {
		return r >= 0 && r < N && c >= 0 && c < M;
	}
}
