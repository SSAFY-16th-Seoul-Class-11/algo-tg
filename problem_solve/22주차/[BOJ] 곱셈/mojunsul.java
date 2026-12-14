import java.io.*;
import java.util.*;;

public class Main {

	public static void main(String[] args) throws IOException {
		StringBuilder sb = new StringBuilder();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int a, b, c;
		a = Integer.parseInt(st.nextToken());
		b = Integer.parseInt(st.nextToken());
		c = Integer.parseInt(st.nextToken());

		a %= c;
		System.out.println(power(a, b, c));

		br.close();
	}

	private static long power(int x, int n, int mod) {
		if (n == 0) return 1L;

		long ret = power(x, n / 2, mod);
		ret = ret * ret % mod;
		if (n % 2 == 1) ret = ret * x % mod;
		return ret;
	}
}
