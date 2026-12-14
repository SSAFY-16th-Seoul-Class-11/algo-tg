/*
문제 정의

N종류의 동전이 있고 각 동전은 금액과 개수가 정해져 있습니다.

모든 동전을 두 사람에게 나누어 주되 두 사람이 받는 총 금액이 정확히 같아야 합니다.
따라서 전체 동전 금액의 합을 total이라고 하면 한 사람이 정확히 total / 2만큼의 동전을 가져갈 수 있는지를 확인하면 됩니다.

전체 금액이 홀수라면 애초에 정확히 절반으로 나눌 수 없으므로 정답은 바로 0입니다.
입력은 정확히 3개의 테스트 케이스가 주어집니다.
*/


/*
접근 방법

이 문제는 "개수가 제한된 동전으로 특정 금액을 만들 수 있는가?"를 묻는
Bounded Knapsack 문제입니다.

단순한 방법으로는 동전 금액 = 10 개수 = 10000
이라면 10원짜리 동전을 10000개의 0/1 아이템으로 펼쳐서
DP를 수행할 수 있습니다.

하지만 이런 방식은 동전 개수가 많아질수록 비효율적입니다.
따라서 다음과 같이 DP를 정의합니다.

dp[money]
현재 동전 종류까지 사용해서 money를 만들 수 없다면 -1
현재 동전 종류까지 사용해서 money를 만들 수 있다면 현재 종류의 동전을 앞으로 몇 개 더 사용할 수 있는지를 저장합니다.

예를 들어 현재 처리하는 동전이 금액 10원, 개수 3개라고 하겠습니다.
이전 동전들만 사용해서 20원을 만들 수 있었다면
dp[20] = 3으로 설정합니다.

즉, 20원은 이미 만들 수 있고 10원짜리 동전을 아직 3개 모두 사용할 수 있다는 의미입니다.

이제 30원을 확인할 때 dp[20] > 0이므로 10원짜리 동전을 하나 사용해서 30원을 만들 수 있습니다.
dp[30] = dp[20] - 1 = 2가 됩니다.

각 동전 종류마다 money를 0부터 target까지 증가시키면서 확인합니다.

1. dp[money] >= 0

현재 동전을 사용하지 않아도 이전 종류의 동전들만으로
money를 만들 수 있었다는 의미입니다.
따라서 현재 동전은 아직 하나도 사용하지 않았으므로
dp[money] = 현재 동전 개수


2. money < coin

현재 동전을 추가해서 money를 만들 수 없습니다.
dp[money] = -1

3. dp[money - coin] <= 0

money - coin을 만들 수 없거나,
만들 수 있어도 현재 동전을 모두 사용한 상태입니다.
따라서 현재 동전을 하나 더 사용할 수 없습니다.
dp[money] = -1

4. 그 외

money - coin을 만들 수 있고 현재 동전도 하나 이상 남아 있습니다.
따라서 현재 동전을 하나 사용해서 money를 만들 수 있습니다.
dp[money] = dp[money - coin] - 1

모든 동전을 처리한 뒤 dp[target] >= 0이면 절반의 금액을 만들 수 있으므로 정답은 1입니다.
*/


/*
문제 풀이
*/

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        /*
        문제에서 테스트 케이스는 정확히 3개가 주어집니다.
        */
        for (int tc = 0; tc < 3; tc++) {

            int N = Integer.parseInt(br.readLine());

            int[] coin = new int[N];
            int[] count = new int[N];

            int total = 0;

            /*
            동전의 금액과 개수를 입력받으면서 전체 금액도 계산합니다.
            */
            for (int i = 0; i < N; i++) {

                StringTokenizer st = new StringTokenizer(br.readLine());

                coin[i] = Integer.parseInt(st.nextToken());
                count[i] = Integer.parseInt(st.nextToken());

                total += coin[i] * count[i];
            }

            /*
            전체 금액이 홀수이면 정확히 절반으로 나눌 수 없습니다.
            */
            if (total % 2 == 1) {
                sb.append(0).append('\n');
                continue;
            }

            int target = total / 2;
            /*
            dp[money]
            -1 : 현재까지의 동전으로 money를 만들 수 없음

            0 이상 :
            money를 만들 수 있으며, 현재 처리 중인 동전을 앞으로 dp[money]개 더 사용할 수 있음
            */
            int[] dp = new int[target + 1];
            Arrays.fill(dp, -1);

            /*
            0원은 아무 동전도 사용하지 않으면 항상 만들 수 있습니다.
            */
            dp[0] = 0;

            /*
            동전 종류를 하나씩 처리합니다.
            */
            for (int i = 0; i < N; i++) {
                int value = coin[i];
                int amount = count[i];
                /*
                금액을 작은 값부터 증가시키면서 확인합니다.

                같은 종류의 동전을 여러 개 사용할 수 있기 때문에
                오름차순으로 진행해야 합니다.
                */
                for (int money = 0; money <= target; money++) {
                    /*
                    이전 동전 종류들만으로 이미 money를 만들 수 있었다면
                    현재 동전은 아직 하나도 사용하지 않은 상태입니다.

                    따라서 현재 동전을 amount개 모두 사용할 수 있습니다.
                    */
                    if (dp[money] >= 0) {
                        dp[money] = amount;
                    }

                    /*
                    현재 동전의 금액보다 money가 작다면
                    현재 동전을 이용해서 새롭게 만들 수 없습니다.
                    */
                    else if (money < value) {
                        dp[money] = -1;
                    }

                    /*
                    money - value를 만들 수 없거나,
                    만들 수 있어도 현재 동전을 모두 사용한 상태라면
                    money를 만들 수 없습니다.
                    */
                    else if (dp[money - value] <= 0) {
                        dp[money] = -1;
                    }
                    /*
                    money - value를 만들 수 있고
                    현재 동전이 하나 이상 남아 있다면

                    현재 동전을 하나 사용해서 money를 만들 수 있습니다.
                    */
                    else {
                        dp[money] = dp[money - value] - 1;
                    }
                }
                /*
                target을 이미 만들 수 있다면
                이후 동전을 확인하지 않아도 됩니다.
                */
                if (dp[target] >= 0) {
                    break;
                }
            }
            /*
            target을 만들 수 있다면 정확히 반으로 나눌 수 있습니다.
            */
            if (dp[target] >= 0) {
                sb.append(1).append('\n');
            } else {
                sb.append(0).append('\n');
            }
        }
        System.out.print(sb);
    }
}


/*
시간복잡도

전체 금액의 합은 최대 100,000원입니다.

목표 금액은 최대 100,000 / 2 = 50,000입니다.

동전 종류의 개수는 최대 100개입니다.
각 동전 종류마다 0부터 target까지 한 번씩 확인하므로 O(N * target)입니다.

공간복잡도

target + 1 크기의 DP 배열을 사용합니다.
따라서 공간복잡도는 O(target)입니다.

핵심 정리

1. 두 사람이 같은 금액을 가져야 하므로 전체 금액의 절반을 만들 수 있는지 확인합니다.
2. 전체 금액이 홀수라면 바로 0입니다.
3. 동전마다 개수가 제한되어 있으므로 Bounded Knapsack 문제입니다.
4. 동전을 하나씩 펼치지 않고 dp[money]에 현재 종류의 동전을 몇 개 더 사용할 수 있는지를 저장합니다.
5. dp[money] >= 0이면 money를 만들 수 있다는 의미입니다.
6. 이전 동전들만으로 money를 만들 수 있었다면 현재 동전의 사용 가능 개수를 count개로 초기화합니다.
7. money - coin에서 현재 동전이 하나 이상 남아 있다면 현재 동전을 하나 더 사용해 money를 만들 수 있습니다.
8. 시간복잡도는 O(N * target)이고 target은 최대 50,000입니다.
*/
