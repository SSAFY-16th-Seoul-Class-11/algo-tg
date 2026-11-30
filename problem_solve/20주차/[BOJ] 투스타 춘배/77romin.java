import java.io.*;
import java.util.*;

public class Main {
    
	public static class Mountain {
        long originH, provH; // 원래 산 높이, 원하는 산 높이

        Mountain(long originH, long provH) {
            this.originH = originH;
            this.provH = provH;
        }
    }

    static int N, P;
    static Mountain[] mountains;
    static List<Integer>[] paths;
    
    static long answer = 0;

    public static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken()); // 산의 수 == 병사의 수
		P = Integer.parseInt(st.nextToken()); // 부대 최초 집결지
        
        mountains = new Mountain[N+1]; // 0제외, 1~N번 산
        StringTokenizer a = new StringTokenizer(br.readLine());
        StringTokenizer b = new StringTokenizer(br.readLine());
        for(int i=1; i<=N; i++) {
            mountains[i] = new Mountain(
                				Long.parseLong(a.nextToken()), 
                				Long.parseLong(b.nextToken()));
        }

        paths = new ArrayList[N+1];
        for(int i=0; i<N+1; i++) // 리스트 배열 인자 초기화
			paths[i] = new ArrayList<>();
        
        for(int i=0; i<N-1; i++) { // 산과 산 사이 길 표시해주기 (양방향)
            st = new StringTokenizer(br.readLine());
            
            int node1 = Integer.parseInt(st.nextToken());
            int node2 = Integer.parseInt(st.nextToken());
            
            paths[node1].add(node2);
            paths[node2].add(node1);
        }
    }

    public static long dfs(int cur, int parent) {
        // 양수: 이 산에서 깎아 내려보낼 수 있는 흙
        // 음수: 이 산(과 아래 서브트리)에서 부족한 흙
        long balance = mountains[cur].originH - mountains[cur].provH;

        for(int next : paths[cur]) {
            if(next == parent) continue;

            long child = dfs(next, cur);
            
            // 자식들에서 부족한 흙(음수)만 부모가 감당해야 함
            // 자식들에서 남는 흙(양수)은 위로 올라올 수 없으므로 무시
            if(child < 0) 
                balance += child;
        }

        return balance;
    }
    
    public static void main(String[] args) throws Exception {
        init();
        long rootBalance = dfs(P, 0);
        if(rootBalance < 0)
            answer += -rootBalance;
        System.out.println(answer);
        // printCur();
    }
    
	
    /* --- Just for Testing --- */
    public static void printCur() {
        for(int i=1; i<=N; i++) {
            System.out.println(i+": "+paths[i]);
        }
    }
}

