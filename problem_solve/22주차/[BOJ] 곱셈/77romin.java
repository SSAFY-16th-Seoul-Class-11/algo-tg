import java.io.*;
import java.util.*;

public class Main {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());
        long c = Long.parseLong(st.nextToken());

        long res = getResult(a, b, c);

        System.out.print(res);
    }

    // 재귀 분할 정복
    private static long getResult(long a, long b, long c) {
        if(b==0) return 1 % c;

        long half = getResult(a, b/2, c);
        long result = (half * half) % c;
        
        if(b % 2 == 1) 
            result = (result * a) % c;
        
        return result;
    }
}

// 시간복잡도: O(log B)
