/*
문제 정의

N x M 크기의 보드에서 K x K 크기의 부분 보드 하나를 잘라
정상적인 체스판으로 만들려고 합니다.

체스판의 색칠 방법은 정확히 두 가지입니다.

1. 왼쪽 위가 W인 경우
   W B W B ...
   B W B W ...
   W B W B ...

2. 왼쪽 위가 B인 경우
   B W B W ...
   W B W B ...
   B W B W ...

모든 K x K 부분 보드 중 다시 칠해야 하는 칸의 최소 개수를 구해야 합니다.
N, M <= 2000이므로 모든 K x K 부분 보드를 확인하면서 각 영역의 K^2개 칸을 직접 비교하면

O(N * M * K^2)까지 증가할 수 있어 너무 느립니다.
따라서 2차원 누적합을 사용합니다.
*/


/*
접근 방법

먼저 전체 보드에 대해 하나의 기준 체스판을 정합니다.
0-based 좌표 (r, c)에 대해 (r + c)가 짝수 -> W, (r + c)가 홀수 -> B가 되어야 한다고 가정합니다.
각 칸이 이 기준 체스판과 다르면 1, 같으면 0이라고 생각합니다.

예를 들어 실제 보드가
B B W
B W B
W B W
라고 하겠습니다.

기준 체스판은
W B W
B W B
W B W
이므로 다른 칸을 표시하면

1 0 0
0 0 0
0 0 0
이 됩니다.

이 값들의 2차원 누적합을 구합니다.

prefix[r][c]를 (1, 1)부터 (r, c)까지의 기준 체스판과 다른 칸의 개수라고 정의합니다.
그러면 임의의 K x K 영역에서 기준 체스판과 다른 칸의 개수를 O(1)에 구할 수 있습니다.

만약 해당 영역에서 기준 체스판과 다른 칸이 mismatch개라면
기준 체스판으로 만들기 위해서는 mismatch개를 다시 칠해야 합니다.

그런데 체스판은 반대 색으로 시작하는 경우도 가능합니다.
기준 체스판과 완전히 반대되는 색이므로 기준과 같은 칸은 반대 체스판에서는 틀린 칸이 됩니다.

따라서 반대 체스판으로 만들기 위해 필요한 칸의 수는 K * K - mismatch입니다.

결국 각 K x K 영역에서는min( mismatch, K * K - mismatch)를 계산하면 됩니다.

여기서 중요한 점은 잘라낸 K x K 영역의 왼쪽 위 위치가 전체 보드에서 홀수/짝수 어디에 있든 상관없다는 것입니다.
우리는 전체 보드를 기준으로 하나의 체스 패턴을 정했고, 그 반대 패턴까지 함께 비교하기 때문에 항상 가능한 두 종류의 체스판을 모두 검사하게 됩니다.
*/


/*
문제 풀이
*/

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        /*
        prefix[r][c]
        (1, 1)부터 (r, c)까지 기준 체스판과 색이 다른 칸의 개수입니다.
        누적합 계산을 편하게 하기 위해 크기를 (N + 1) x (M + 1)로 만듭니다.
        */
        int[][] prefix = new int[N + 1][M + 1];

        /*
        전체 보드를 입력받으면서 바로 누적합을 계산합니다.
        기준 패턴은 0-based 기준
        (r + c)가 짝수 -> W
        (r + c)가 홀수 -> B
        */
        for (int r = 1; r <= N; r++) {

            String row = br.readLine();

            for (int c = 1; c <= M; c++) {

                /*
                실제 배열에서는 r, c가 1-based입니다.

                (r + c)가 짝수일 때 W라고 두어도
                전체적으로 동일한 체스 패턴이 됩니다.

                예)
                (1, 1) -> 2 -> 짝수 -> W
                (1, 2) -> 3 -> 홀수 -> B
                */
                char expected;

                if ((r + c) % 2 == 0) {
                    expected = 'W';
                } else {
                    expected = 'B';
                }

                /*
                현재 칸이 기준 체스판과 다르면 1, 같으면 0입니다.
                */
                int mismatch = 0;

                if (row.charAt(c - 1) != expected) {
                    mismatch = 1;
                }

                /*
                2차원 누적합

                왼쪽 영역 + 위쪽 영역 - 두 영역에서 중복된 왼쪽 위 영역 + 현재 값
                */
                prefix[r][c] = prefix[r - 1][c] + prefix[r][c - 1] - prefix[r - 1][c - 1] + mismatch;
            }
        }

        int answer = Integer.MAX_VALUE;
        int total = K * K;

        /*
        K x K 부분 보드의 오른쪽 아래 좌표를 (r, c)라고 생각합니다.
        그러면 왼쪽 위 좌표는 (r - K + 1, c - K + 1)입니다.
        */
        for (int r = K; r <= N; r++) {
            for (int c = K; c <= M; c++) {
                /*
                K x K 영역에서 기준 체스판과 다른 칸의 개수입니다.
                영역: row : r-K+1 ~ r, col : c-K+1 ~ c
                */
                int mismatch = prefix[r][c] - prefix[r - K][c] - prefix[r][c - K] + prefix[r - K][c - K];
                /*
                첫 번째 체스판으로 만들기 mismatch
                */
                int first = mismatch;

                /*
                완전히 반대되는 두 번째 체스판으로 만들기
                전체 K^2개 중 첫 번째 패턴에서 맞았던 칸을 이번에는 다시 칠해야 합니다.
                따라서 K^2 - mismatch입니다.
                */
                int second = total - mismatch;

                /*
                두 체스판 중 더 적게 다시 칠하는 경우를 선택합니다.
                */
                answer = Math.min(answer, Math.min(first, second));
            }
        }
        System.out.println(answer);
    }
}


/*
시간복잡도

N x M개의 모든 칸을 한 번씩 확인하면서
2차원 누적합을 만듭니다.
O(N * M)

가능한 K x K 부분 보드의 개수는 (N - K + 1) * (M - K + 1)이고 각 영역의 합은 누적합으로 O(1)에 구합니다.
따라서 이 과정도 O(N * M)입니다.
전체 시간복잡도는 O(N * M)입니다.

공간복잡도

(N + 1) x (M + 1) 크기의 누적합 배열을 사용합니다.
따라서 공간복잡도는 O(N * M)입니다.

핵심 정리

1. 체스판은 W로 시작하는 경우와 B로 시작하는 경우 두 가지뿐입니다.
2. 전체 보드에 하나의 기준 체스 패턴을 정합니다.
3. 각 칸이 기준 패턴과 다르면 1, 같으면 0으로 생각합니다.
4. 이 값으로 2차원 누적합을 만듭니다.
5. 임의의 K x K 영역의 mismatch 개수를 O(1)에 구합니다.
6. 기준 체스판으로 만드는 비용은 mismatch입니다.
7. 반대 체스판으로 만드는 비용은 K*K - mismatch입니다.
8. 두 값 중 작은 값을 모든 K x K 영역에 대해 비교합니다.
9. 전체 시간복잡도는 O(N * M)입니다.
*/
