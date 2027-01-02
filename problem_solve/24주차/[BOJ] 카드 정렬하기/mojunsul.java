import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

;

public class Main {

	static int N;
	static int[] input;

	public static void main(String[] args) throws IOException {
		readInput();
		System.out.println(solve());
	}

	private static void readInput() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		N = Integer.parseInt(br.readLine());
		input = new int[N];

		for (int i = 0; i < N; i++) {
			input[i] = Integer.parseInt(br.readLine());
		}

		br.close();
	}

	private static int solve() {
		PriorityQueue<Integer> pq = new PriorityQueue<>();

		for (int i = 0; i < N; i++) {
			pq.offer(input[i]);
		}

		int ans = 0;
		while (pq.size() > 1) {
			Integer p1 = pq.poll();
			Integer p2 = pq.poll();

			int sum = p1 + p2;
			pq.offer(sum);
			ans += sum;
		}

		return ans;
	}
}
