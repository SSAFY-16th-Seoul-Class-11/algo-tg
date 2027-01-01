import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

;

public class Main {

	static StringBuilder sb = new StringBuilder();
	static int N;
	static int[] towers;

	public static void main(String[] args) throws IOException {
		readInput();
		solve();
		System.out.println(sb);
	}

	private static void readInput() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		N = Integer.parseInt(br.readLine());
		towers = new int[N];

		StringTokenizer st = new StringTokenizer(br.readLine());

		for (int i = 0; i < N; i++) {
			towers[i] = Integer.parseInt(st.nextToken());
		}

		br.close();
	}

	private static void solve() {
		Deque<Node> stack = new ArrayDeque<>();

		for (int i = 0; i < N; i++) {
			int height = towers[i];

			while (!stack.isEmpty() && stack.peekLast().value <= height) {
				stack.removeLast();
			}

			int target = 0;
			if (!stack.isEmpty()) {
				target = stack.peekLast().idx;
			}
			sb.append(target).append(" ");
			stack.addLast(new Node(i + 1, height));
		}
	}

	static class Node {
		int idx, value;

		public Node(int idx, int value) {
			this.idx = idx;
			this.value = value;
		}
	}
}
