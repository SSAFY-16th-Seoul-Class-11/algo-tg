import java.io.*;

public class Main {

	static StringBuilder sb = new StringBuilder();
	static int size;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		size = Integer.parseInt(br.readLine());

		for (int i = 0; i < size; i++) {
			printBlank();
			printSlash(i);
			sb.append(" ");
			printSlash(i);
			sb.append(" ");
			printRevSlash(i);
			sb.append("\n");
		}
		for (int i = 0; i < size; i++) {
			printSlash(i);
			printBlank();
			sb.append(" ");
			printRevSlash(i);
			sb.append(" ");
			printSlash(i);
			sb.append("\n");
		}
		System.out.println(sb);
		br.close();
	}

	static void printBlank(){
		for (int i = 0; i < size; i++) {
			sb.append(" ");
		}
	}

	static void printSlash(int n) {
		for (int i = 0; i < size - n - 1; i++) {
			sb.append(" ");
		}
		sb.append("*");
		for (int i = size - n; i < size; i++) {
			sb.append(" ");
		}
	}

	static void printRevSlash(int n) {
		for (int i = 0; i < n; i++) {
			sb.append(" ");
		}
		sb.append("*");
		for (int i = n + 1; i < size; i++) {
			sb.append(" ");
		}
	}
}
