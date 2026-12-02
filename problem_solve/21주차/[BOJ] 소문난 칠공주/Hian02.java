/*
문제 정의

5 x 5 자리에는 총 25명의 학생이 있으며 각 학생은 S(이다솜파) 또는 Y(임도연파)입니다.

7명을 선택해서 "소문난 칠공주"를 만들어야 하며 다음 조건을 만족해야 합니다.

1. 정확히 7명을 선택해야 합니다.
2. 선택된 7명의 자리는 상하좌우로 서로 연결되어 있어야 합니다.
3. 7명 중 S가 최소 4명 이상이어야 합니다.

조건을 만족하는 서로 다른 7명 조합의 개수를 구하는 문제입니다.
*/


/*
접근 방법

25명 중 7명을 선택하는 모든 조합을 DFS로 생성합니다.

25C7 = 480,700

정도이므로 완전탐색이 가능합니다.


선택 과정에서는 Y의 개수를 함께 관리합니다.

7명 중 S가 최소 4명이어야 하므로 Y는 최대 3명까지만 포함될 수 있습니다.

따라서 선택 과정에서 Y가 4명이 되는 순간 해당 경우는 더 이상 정답이 될 수 없으므로 가지치기합니다.


7명을 모두 선택했다면 연결성을 확인합니다.

선택된 7명 중 한 명을 시작점으로 BFS를 수행하면서 상하좌우로 인접한 선택된 학생만 이동합니다.

BFS로 방문한 학생 수가 7명이라면 모든 학생이 하나로 연결되어 있다는 의미이므로 정답을 1 증가시킵니다.


자리 번호를 0 ~ 24의 1차원 번호로 생각하면 구현하기 편합니다.

index = r * 5 + c

반대로

r = index / 5
c = index % 5

로 행과 열을 구할 수 있습니다.
*/


/*
문제 풀이
*/

import java.io.*;
import java.util.*;

public class Main {

    static char[][] board = new char[5][5];

    /*
    selected[i] = i번 자리가 현재 7명 조합에 선택되어 있는지 여부
    */
    static boolean[] selected = new boolean[25];

    /*
    현재 선택된 학생들의 번호를 저장합니다.
    연결성 검사에서 시작점을 찾기 위해 사용합니다.
    */
    static int[] picked = new int[7];

    static int answer = 0;


    /*
    start  : 다음 학생 선택을 시작할 번호
    count  : 현재까지 선택한 학생 수
    yCount : 현재까지 선택한 Y의 수
    */
    static void combination(int start, int count, int yCount) {

        /*
        Y가 4명 이상이면 S가 최대 3명밖에 될 수 없으므로 조건을 만족할 수 없습니다.
        */
        if (yCount >= 4) {
            return;
        }


        /*
        7명을 모두 선택한 경우입니다.

        yCount <= 3이라는 것은 자동으로 S가 4명 이상이라는 의미입니다.
        */
        if (count == 7) {

            /*
            선택된 7명이 상하좌우로 모두 연결되어 있다면 정답입니다.
            */
            if (isConnected()) {
                answer++;
            }

            return;
        }


        /*
        앞으로 남아 있는 학생 수가 필요한 선택 인원보다 적다면 더 이상 진행할 수 없습니다.
        */
        if (25 - start < 7 - count) {
            return;
        }


        /*
        start부터 학생을 하나씩 선택합니다.

        이전 번호보다 큰 번호만 선택하기 때문에 순열이 아니라 조합을 만들 수 있습니다.
        */
        for (int i = start; i < 25; i++) {

            int r = i / 5;
            int c = i % 5;


            selected[i] = true;
            picked[count] = i;


            /*
            현재 학생이 Y이면 yCount를 1 증가시킵니다.
            */
            if (board[r][c] == 'Y') {

                combination(
                    i + 1,
                    count + 1,
                    yCount + 1
                );
            }

            /*
            현재 학생이 S이면 yCount는 그대로입니다.
            */
            else {

                combination(
                    i + 1,
                    count + 1,
                    yCount
                );
            }


            /*
            백트래킹
            */
            selected[i] = false;
        }
    }


    /*
    현재 선택된 7명의 학생이 상하좌우로 모두 연결되어 있는지 확인합니다.
    */
    static boolean isConnected() {

        boolean[] visited = new boolean[25];

        Queue<Integer> queue = new ArrayDeque<>();


        /*
        선택된 7명 중 첫 번째 학생에서 BFS를 시작합니다.
        */
        int start = picked[0];

        queue.offer(start);
        visited[start] = true;


        int count = 1;


        /*
        상, 하, 좌, 우
        */
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};


        while (!queue.isEmpty()) {

            int current = queue.poll();

            int r = current / 5;
            int c = current % 5;


            for (int d = 0; d < 4; d++) {

                int nr = r + dr[d];
                int nc = c + dc[d];


                /*
                5 x 5 범위를 벗어나면 이동할 수 없습니다.
                */
                if (nr < 0 || nr >= 5 || nc < 0 || nc >= 5) {
                    continue;
                }


                int next = nr * 5 + nc;


                /*
                7명에 포함되지 않은 학생의 자리라면 이동할 수 없습니다.
                */
                if (!selected[next]) {
                    continue;
                }


                /*
                이미 방문한 자리라면 다시 확인하지 않습니다.
                */
                if (visited[next]) {
                    continue;
                }


                visited[next] = true;

                queue.offer(next);

                count++;
            }
        }


        /*
        선택된 7명 모두에게 도달했다면 하나의 연결된 그룹입니다.
        */
        return count == 7;
    }


    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );


        /*
        5 x 5 자리 입력
        */
        for (int r = 0; r < 5; r++) {
            board[r] = br.readLine().toCharArray();
        }


        /*
        0번 자리부터 7명을 조합으로 선택합니다.
        */
        combination(0, 0, 0);


        System.out.println(answer);
    }
}


/*
시간복잡도

25명 중 7명을 선택하는 경우의 수는

C(25, 7) = 480,700

입니다.

각 조합마다 최대 7개의 선택된 위치를 BFS로 확인합니다.
BFS에서는 각 위치에서 최대 4방향을 확인하므로 연결성 검사는 매우 작습니다.

따라서 전체 시간복잡도는 대략

O(C(25, 7) * 7)

정도로 볼 수 있습니다.

또한 Y가 4명이 되는 순간 탐색을 중단하는 가지치기를 하기 때문에 실제 탐색량은 더 작습니다.

제한 시간 안에 충분히 해결할 수 있습니다.


공간복잡도

board는 5 x 5로 고정되어 있습니다.
selected 배열은 크기 25입니다.
picked 배열은 크기 7입니다.
BFS의 visited와 Queue 역시 최대 25개의 공간만 사용합니다.

따라서 추가 공간복잡도는 사실상 O(1)입니다.


핵심 정리

1. 25명 중 7명을 조합으로 선택합니다.
2. S가 최소 4명이므로 Y는 최대 3명까지 선택할 수 있습니다.
3. DFS 중 Y가 4명이 되면 즉시 가지치기합니다.
4. 7명을 선택했다면 한 명을 시작점으로 BFS를 수행합니다.
5. BFS에서는 선택된 자리끼리만 상하좌우로 이동합니다.
6. BFS로 7명을 모두 방문할 수 있다면 7명의 자리가 모두 연결된 것입니다.
7. 조건을 만족하는 모든 조합의 개수를 세면 정답입니다.
*/
