/*
문제 정의

자연수 A, B, C가 주어질 때
A^B mod C를 구하는 문제입니다.

A, B, C는 최대 2,147,483,647이므로 A를 B번 직접 곱하는 방법은 사용할 수 없습니다.
예를 들어 B가 2,000,000,000이라면 20억 번의 곱셈이 필요하기 때문에 시간 제한을 만족할 수 없습니다.
*/


/*
접근 방법

분할 정복을 이용한 빠른 거듭제곱을 사용합니다.

거듭제곱은 다음과 같이 절반으로 나눌 수 있습니다.
B가 짝수라면 A^B = A^(B/2) * A^(B/2)
B가 홀수라면 A^B = A^(B/2) * A^(B/2) * A

예를 들어 A^11을 구한다고 하면
A^11 = A^5 * A^5 * A이고 A^5 = A^2 * A^2 * A처럼 계속 절반으로 줄여나갈 수 있습니다.

따라서 B를 매번 절반으로 줄일 수 있으므로 시간복잡도는 O(log B)가 됩니다.

또한 나머지 연산에는 다음 성질이 있습니다.
(a * b) % C = ((a % C) * (b % C)) % C

따라서 매우 큰 A^B를 실제로 계산할 필요 없이
곱셈을 할 때마다 C로 나눈 나머지만 유지하면 됩니다.

주의할 점은 곱셈 결과가 int 범위를 넘어갈 수 있다는 것입니다.
A와 C가 최대 약 21억이므로 약 21억 * 약 21억은 int 범위를 초과합니다.

따라서 계산 과정에서는 long을 사용해야 합니다.
*/


/*
문제 풀이
*/

import java.io.*;
import java.util.*;

public class Main {

    static long A;
    static long C;
    /*
    A^exponent % C를 반환합니다.
    */
    static long power(long exponent) {
        /*
        A^1 % C
        */
        if (exponent == 1) {
            return A % C;
        }
        /*
        지수를 절반으로 나누어 계산합니다.
        */
        long half = power(exponent / 2);
        /*
        A^(B/2) * A^(B/2)
        */
        long result = (half * half) % C;
        /*
        B가 홀수라면 A가 하나 더 필요합니다.
        A^B = A^(B/2) * A^(B/2) * A
        */
        if (exponent % 2 == 1) {
            result = (result * A) % C;
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());
        C = Long.parseLong(st.nextToken());

        System.out.println(power(B));
    }
}


/*
시간복잡도

power(B)를 호출할 때마다 지수를 절반으로 줄입니다.

B
B / 2
B / 4
B / 8
...

과 같이 진행되므로 재귀 호출 횟수는 약 log2(B)번입니다.
따라서 시간복잡도는 O(log B)입니다.

공간복잡도
재귀 호출 깊이가 O(log B)이므로
O(log B)의 공간을 사용합니다.

핵심 정리

1. A를 B번 직접 곱하면 O(B)이므로 시간 초과가 발생합니다.
2. 지수를 절반씩 나누는 분할 정복을 사용합니다.
3. B가 짝수이면 A^B = A^(B/2) * A^(B/2)입니다.
4. B가 홀수이면 A^B = A^(B/2) * A^(B/2) * A입니다.
5. 곱셈할 때마다 C로 나머지 연산을 수행합니다.
6. 중간 곱셈 결과가 int 범위를 넘으므로 long을 사용합니다.
7. 전체 시간복잡도는 O(log B)입니다.
*/
