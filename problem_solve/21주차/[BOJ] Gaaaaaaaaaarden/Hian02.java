/*
문제 정의

N x M 크기의 정원이 주어집니다.

각 칸은 다음 중 하나입니다.

0 : 호수
1 : 일반 땅
2 : 배양액을 처음 뿌릴 수 있는 땅

초록색 배양액 G개와 빨간색 배양액 R개를 반드시 모두 사용해야 하며, 서로 다른 위치에 뿌려야 합니다.

배양액은 매초 상하좌우의 아직 배양액이 도달하지 않은 땅으로 퍼집니다.

초록색과 빨간색 배양액이 어떤 칸에 같은 시간에 도착하면 그 칸에는 꽃이 피어납니다.
꽃이 핀 칸에서는 더 이상 배양액이 퍼지지 않습니다.

배양액의 시작 위치를 적절하게 정했을 때 만들 수 있는 꽃의 최대 개수를 구하는 문제입니다.
*/


/*
접근 방법

문제를 두 단계로 나눕니다.

1. 배양액을 뿌릴 위치와 색을 결정합니다.
배양액을 뿌릴 수 있는 칸, 즉 값이 2인 칸은 최대 10개입니다.

각 후보 위치는
0 : 배양액을 뿌리지 않음
1 : 초록색 배양액
2 : 빨간색 배양액
중 하나가 될 수 있습니다.

DFS를 이용해서 후보 위치를 하나씩 확인하면서 정확히 초록색 G개, 빨간색 R개를 선택합니다.
모든 배양액의 위치가 결정되면 BFS로 꽃의 개수를 계산합니다.


2. 초록색과 빨간색을 동시에 BFS로 확산합니다.
각 칸에 다음 정보를 저장합니다.

color[r][c]
0 : 아직 배양액이 도착하지 않음
1 : 초록색
2 : 빨간색
3 : 꽃

time[r][c]
해당 배양액이 처음 도착한 시간

모든 초록색과 빨간색 시작점을 동시에 Queue에 넣고 BFS를 시작합니다.

현재 배양액이 다음 칸으로 이동할 때 다음과 같이 처리합니다.
A. 아직 아무 배양액도 도착하지 않은 칸
color[nr][nc] == 0이면 현재 색으로 방문하고
time[nr][nc] = time[r][c] + 1로 설정한 뒤 Queue에 넣습니다.

B. 반대 색의 배양액이 이미 도착한 칸
예를 들어 현재 초록색인데 다음 칸에는 빨간색이 도착해 있다고 하겠습니다.
두 배양액의 도착 시간이 같다면 꽃이 피어납니다.
time[nr][nc] == time[r][c] + 1이면 color[nr][nc] = 3으로 변경하고 꽃의 개수를 증가시킵니다.

C. 꽃이 핀 칸
꽃에서는 더 이상 배양액이 퍼지면 안 됩니다.
따라서 Queue에서 꺼낸 현재 칸의 color가 3이면 확산시키지 않고 넘어갑니다.

이 부분이 중요합니다.
초록색이 먼저 어떤 칸에 도착하면 그 칸은 Queue에 들어갑니다.
같은 시간에 빨간색도 도착하면 해당 칸을 꽃으로 변경합니다.
하지만 초록색 상태로 이미 Queue에 들어가 있을 수 있습니다.

따라서 Queue에서 꺼낼 때 if (color[r][c] == FLOWER) continue;를 반드시 해줘야 꽃에서 다시 배양액이 퍼지는 것을 막을 수 있습니다.
*/


/*
문제 풀이
*/

import java.io.*;
import java.util.*;

public class Main {

    static final int EMPTY = 0;
    static final int GREEN = 1;
    static final int RED = 2;
    static final int FLOWER = 3;

    static int N, M, G, R;

    static int[][] map;

    /*
    배양액을 처음 뿌릴 수 있는 위치들
    */
    static ArrayList<Point> candidates = new ArrayList<>();

    /*
    select[i]
    0 : 사용하지 않음
    1 : 초록색
    2 : 빨간색
    */
    static int[] select;

    static int answer;

    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};


    static class Point {
        int r;
        int c;
        Point(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }


    /*
    배양액을 뿌릴 위치와 색을 선택합니다.

    index      : 현재 확인하는 후보 위치
    greenCount: 현재까지 사용한 초록색 배양액 개수
    redCount  : 현재까지 사용한 빨간색 배양액 개수
    */
    static void dfs(int index, int greenCount, int redCount) {
        /*
        필요한 초록색과 빨간색을 모두 사용했다면 현재 배치로 BFS를 수행합니다.
        */
        if (greenCount == G && redCount == R) {

            answer = Math.max(answer, bfs());

            return;
        }

        /*
        모든 후보를 확인했는데 배양액을 모두 사용하지 못한 경우입니다.
        */
        if (index == candidates.size()) {
            return;
        }


        /*
        필요한 개수보다 많이 사용할 수는 없습니다.
        */
        if (greenCount > G || redCount > R) {
            return;
        }


        /*
        앞으로 남은 후보 칸의 개수입니다.
        */
        int remain = candidates.size() - index;

        /*
        남은 후보를 전부 사용해도 필요한 배양액 수를 채울 수 없다면 탐색을 종료합니다.
        */
        int need = (G - greenCount) + (R - redCount);

        if (remain < need) {
            return;
        }


        /*
        1. 현재 위치에 배양액을 뿌리지 않는 경우
        */
        select[index] = EMPTY;
        dfs(index + 1,greenCount, redCount);


        /*
        2. 현재 위치에 초록색 배양액을 뿌리는 경우
        */
        if (greenCount < G) {
            select[index] = GREEN;
            dfs{index + 1,greenCount + 1, redCount);
        }


        /*
        3. 현재 위치에 빨간색 배양액을 뿌리는 경우
        */
        if (redCount < R) {

            select[index] = RED;

            dfs(index + 1,greenCount,redCount + 1);
        }

        select[index] = EMPTY;
    }

    /*
    현재 선택된 배양액 배치에서 꽃의 개수를 계산합니다.
    */
    static int bfs() {
        /*
        color[r][c]
        0 : 아직 도달하지 않음
        1 : 초록색
        2 : 빨간색
        3 : 꽃
        */
        int[][] color = new int[N][M];


        /*
        time[r][c] = 해당 위치에 배양액이 처음 도착한 시간
        */
        int[][] time = new int[N][M];


        /*
        한 칸은 첫 번째 배양액이 도착했을 때 최대 한 번 Queue에 들어가므로 N*M 크기의 배열을 Queue로 사용할 수 있습니다.

        위치는 r * M + c 형태로 저장합니다.
        */
        int[] queue = new int[N * M];

        int front = 0;
        int rear = 0;


        /*
        모든 초록색과 빨간색 시작점을 동시에 Queue에 넣습니다.
        */
        for (int i = 0; i < candidates.size(); i++) {

            if (select[i] == EMPTY) {
                continue;
            }

            Point point = candidates.get(i);
            color[point.r][point.c] = select[i];

            /*
            시작 위치는 0초에 배양액이 존재한다고 처리합니다.
            */
            time[point.r][point.c] = 0;
            queue[rear++] = point.r * M + point.c;
        }

        int flowerCount = 0;

        /*
        동시 확산 BFS
        */
        while (front < rear) {

            int position = queue[front++];

            int r = position / M;
            int c = position % M;


            /*
            이 위치가 Queue에 들어간 뒤 반대 색이 같은 시간에 도착해서 꽃으로 바뀌었을 수도 있습니다.

            꽃에서는 더 이상 배양액이 퍼지면 안 됩니다.
            */
            if (color[r][c] == FLOWER) {
                continue;
            }


            int currentColor = color[r][c];

            /*
            상하좌우로 확산합니다.
            */
            for (int d = 0; d < 4; d++) {

                int nr = r + dr[d];
                int nc = c + dc[d];


                /*
                정원 범위 확인
                */
                if (nr < 0 || nr >= N || nc < 0 || nc >= M) {
                    continue;
                }


                /*
                호수에는 배양액이 퍼질 수 없습니다.

                값이 1 또는 2인 곳은 모두 배양액이 퍼질 수 있는 땅입니다.
                */
                if (map[nr][nc] == 0) {
                    continue;
                }


                int nextTime = time[r][c] + 1;


                /*
                아직 어떤 배양액도 도착하지 않은 위치라면 현재 색으로 방문합니다.
                */
                if (color[nr][nc] == EMPTY) {

                    color[nr][nc] = currentColor;

                    time[nr][nc] = nextTime;

                    queue[rear++] = nr * M + nc;
                }


                /*
                이미 다른 색의 배양액이 도착해 있는 경우입니다.

                같은 시간에 도착했다면 꽃이 피어납니다.
                */
                else if (color[nr][nc] != currentColor
                        && color[nr][nc] != FLOWER
                        && time[nr][nc] == nextTime) {

                    color[nr][nc] = FLOWER;

                    flowerCount++;
                }
            }
        }


        return flowerCount;
    }


    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;


        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        G = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());


        map = new int[N][M];


        /*
        정원을 입력받으면서 배양액을 처음 뿌릴 수 있는 위치를 저장합니다.
        */
        for (int r = 0; r < N; r++) {

            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < M; c++) {

                map[r][c] = Integer.parseInt(st.nextToken());


                if (map[r][c] == 2) {

                    candidates.add(
                        new Point(r, c)
                    );
                }
            }
        }


        select = new int[candidates.size()];

        answer = 0;


        /*
        배양액의 모든 가능한 배치를 탐색합니다.
        */
        dfs(0, 0, 0);


        System.out.println(answer);
    }
}


/*
시간복잡도

배양액을 뿌릴 수 있는 후보 칸의 개수를 K라고 하겠습니다.
K <= 10입니다.
초록색 G개와 빨간색 R개를 선택하는 경우의 수는 C(K, G) * C(K - G, R)입니다.

각 배치마다 N x M 크기의 정원에서 BFS를 수행합니다.
BFS에서는 각 칸을 최대 한 번씩 Queue에 넣으므로 O(N * M)입니다.

따라서 전체 시간복잡도는 O( C(K, G)* C(K - G, R) * N * M)입니다.

핵심 정리

1. 배양액을 처음 뿌릴 수 있는 칸은 최대 10개이므로 완전탐색이 가능합니다.
2. DFS로 각 후보에 초록색, 빨간색, 사용하지 않음을 선택합니다.
3. 초록색 G개와 빨간색 R개를 반드시 모두 사용해야 합니다.
4. 하나의 배치가 완성되면 초록색과 빨간색을 모두 Queue에 넣고 동시에 BFS를 시작합니다.
5. 각 칸에 배양액의 색과 도착 시간을 함께 저장합니다.
6. 반대 색이 같은 시간에 도착하면 꽃이 피어납니다.
7. 서로 다른 시간에 도착한 경우에는 꽃이 피지 않습니다.
8. 꽃이 핀 칸에서는 더 이상 배양액이 확산되면 안 됩니다.
9. 이미 Queue에 들어간 칸이 나중에 꽃으로 바뀔 수 있으므로 Queue에서 꺼낼 때 FLOWER인지 반드시 확인해야 합니다.
*/
