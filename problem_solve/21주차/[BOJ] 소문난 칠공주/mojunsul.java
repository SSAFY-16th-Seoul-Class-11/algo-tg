import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

	static final int[] dr = {0, 0, 1, -1};
	static final int[] dc = {1, -1, 0, 0};

	static boolean[][] map = new boolean[5][5];
	static boolean[][] picked = new boolean[5][5];
	static int ans = 0;

	public static void main(String[] args) throws IOException {
		readInput();
		comb(0,0);
		System.out.println(ans);
	}

	private static void readInput() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		for (int i = 0; i < 5; i++) {
			String line = br.readLine();
			for (int j = 0; j < 5; j++) {
				map[i][j] = line.charAt(j) == 'S';
			}
		}
	}

	private static void comb(int idx, int cnt) {
		if (cnt == 7) {
			int last = idx - 1;
			if (isSMajority() && isConnected(last / 5, last % 5)) ans++;
			return;
		}

		for (int i = idx; i <= 25 - (7 - cnt); i++) {
			picked[i / 5][i % 5] = true;
			comb(i + 1, cnt + 1);
			picked[i / 5][i % 5] = false;
		}
	}

	private static boolean isSMajority() {
		int s = 0;

		for (int r = 0; r < 5; r++) {
			for (int c = 0; c < 5; c++) {
				if (picked[r][c] && map[r][c]) s++;
			}
		}

		return s >= 4;
	}

	private static boolean isConnected(int sr, int sc) {
		boolean[][] visited = new boolean[5][5];
		Queue<int[]> queue = new ArrayDeque<>();
		visited[sr][sc] = true;
		queue.offer(new int[] {sr, sc});
		int count = 1;

		while (!queue.isEmpty()) {
			int[] cur = queue.poll();

			for (int d = 0; d < 4; d++) {
				int nr = cur[0] + dr[d];
				int nc = cur[1] + dc[d];
				if (!isIn(nr, nc) || !picked[nr][nc] || visited[nr][nc]) continue;

				visited[nr][nc] = true;
				queue.offer(new int[] {nr, nc});
				count++;
			}
		}

		return count == 7;
	}

	private static boolean isIn(int r, int c) {
		return r >= 0 && r < 5 && c >= 0 && c < 5;
	}
}
