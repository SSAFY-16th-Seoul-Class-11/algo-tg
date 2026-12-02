/*
문제 정의

N개의 계란이 일렬로 놓여 있습니다.

각 계란은

내구도 S
무게 W

를 가지고 있습니다.

i번 계란으로 j번 계란을 치면

i번 계란 내구도 -= j번 계란 무게
j번 계란 내구도 -= i번 계란 무게

가 됩니다.

내구도가 0 이하가 되면 해당 계란은 깨진 상태입니다.


계란은 반드시 왼쪽부터 순서대로 한 번씩 들어야 합니다.

현재 들고 있는 계란이 이미 깨져 있거나,
깨지지 않은 다른 계란이 하나도 없다면
아무것도 치지 않고 다음 계란으로 넘어갑니다.

모든 과정을 수행했을 때 깨뜨릴 수 있는 계란의 최대 개수를 구해야 합니다.
*/


/*
접근 방법

DFS + 백트래킹을 사용합니다.

dfs(index, brokenCount)

index       : 현재 손에 들 계란 번호
brokenCount : 현재까지 깨진 계란 개수


현재 index번 계란이 깨져 있다면 다른 계란을 칠 수 없으므로

dfs(index + 1, brokenCount)

로 넘어갑니다.


현재 계란이 깨지지 않았다면
다른 깨지지 않은 계란을 하나씩 골라 충돌시킵니다.

충돌 전

durability[index] > 0
durability[target] > 0

인 상태에서

durability[index]  -= weight[target]
durability[target] -= weight[index]

로 변경합니다.


충돌 후 새롭게 깨진 계란의 개수를 확인하여 brokenCount에 추가하고
다음 계란으로 DFS를 진행합니다.

탐색이 끝난 후에는 다른 경우를 확인해야 하므로

durability[index]  += weight[target]
durability[target] += weight[index]

로 반드시 원상복구합니다.


또 하나 중요한 경우가 있습니다.

현재 들고 있는 계란은 멀쩡하지만
다른 모든 계란이 이미 깨져 있다면 칠 대상이 없습니다.

이 경우에도 그냥 다음 계란으로 넘어가야 합니다.
*/


/*
문제 풀이
*/

import java.io.*;
import java.util.*;

public class Main {

    static int N;

    /*
    durability[i] : i번 계란의 현재 내구도
    weight[i]     : i번 계란의 무게
    */
    static int[] durability;
    static int[] weight;

    static int answer = 0;


    /*
    index       : 현재 손에 들 계란
    brokenCount : 현재까지 깨진 계란 개수
    */
    static void dfs(int index, int brokenCount) {

        /*
        현재까지 깨진 계란의 최대 개수를 갱신합니다.
        */
        answer = Math.max(answer, brokenCount);


        /*
        모든 계란을 한 번씩 들었다면 종료합니다.
        */
        if (index == N) {
            return;
        }


        /*
        현재 들 계란이 이미 깨져 있다면
        다른 계란을 칠 수 없으므로 다음 계란으로 넘어갑니다.
        */
        if (durability[index] <= 0) {

            dfs(index + 1, brokenCount);

            return;
        }


        /*
        실제로 칠 수 있는 계란이 존재했는지 확인합니다.
        */
        boolean hit = false;


        /*
        현재 계란으로 칠 수 있는 모든 다른 계란을 확인합니다.
        */
        for (int target = 0; target < N; target++) {

            /*
            자기 자신은 칠 수 없습니다.
            */
            if (target == index) {
                continue;
            }


            /*
            이미 깨진 계란은 칠 수 없습니다.
            */
            if (durability[target] <= 0) {
                continue;
            }


            hit = true;


            /*
            충돌하기 전에는 두 계란 모두 살아 있습니다.

            충돌 후 새로 깨지는 계란의 개수를 계산합니다.
            */
            durability[index] -= weight[target];
            durability[target] -= weight[index];


            int newlyBroken = 0;


            /*
            현재 들고 있는 계란이 이번 충돌로 깨졌습니다.
            */
            if (durability[index] <= 0) {
                newlyBroken++;
            }


            /*
            상대 계란이 이번 충돌로 깨졌습니다.
            */
            if (durability[target] <= 0) {
                newlyBroken++;
            }


            /*
            다음 계란으로 이동합니다.
            */
            dfs(
                index + 1,
                brokenCount + newlyBroken
            );


            /*
            백트래킹

            다른 상대 계란을 치는 경우를 확인하기 위해
            충돌 전 상태로 내구도를 복구합니다.
            */
            durability[index] += weight[target];
            durability[target] += weight[index];
        }


        /*
        현재 계란은 멀쩡하지만
        다른 모든 계란이 깨져 있어서 칠 대상이 없는 경우입니다.

        문제 조건에 따라 아무것도 치지 않고 다음 계란으로 넘어갑니다.
        */
        if (!hit) {

            dfs(index + 1, brokenCount);
        }
    }


    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st;


        N = Integer.parseInt(br.readLine());


        durability = new int[N];
        weight = new int[N];


        /*
        각 계란의 내구도와 무게를 입력받습니다.
        */
        for (int i = 0; i < N; i++) {

            st = new StringTokenizer(br.readLine());

            durability[i] = Integer.parseInt(st.nextToken());
            weight[i] = Integer.parseInt(st.nextToken());
        }


        /*
        0번 계란부터 시작합니다.
        */
        dfs(0, 0);


        System.out.println(answer);
    }
}


/*
시간복잡도

N <= 8입니다.

각 계란을 들었을 때 최대 N-1개의 다른 계란을 선택할 수 있습니다.

따라서 최악의 경우 대략

O((N - 1)^N)

수준의 완전탐색이 발생할 수 있습니다.

하지만 N이 최대 8이고,
계란이 깨질수록 선택할 수 있는 대상이 줄어들기 때문에 충분히 빠르게 해결할 수 있습니다.


공간복잡도

durability 배열과 weight 배열에 O(N)의 공간을 사용합니다.

DFS 깊이는 최대 N입니다.

따라서 전체 공간복잡도는

O(N)

입니다.


핵심 정리

1. 계란은 반드시 왼쪽부터 순서대로 한 번씩 들어야 합니다.
2. 현재 계란이 깨져 있으면 아무것도 치지 않고 다음 계란으로 넘어갑니다.
3. 현재 계란이 살아 있다면 깨지지 않은 다른 계란을 하나씩 모두 쳐봅니다.
4. 충돌하면 두 계란 모두 상대 계란의 무게만큼 내구도가 감소합니다.
5. 충돌 직후 새롭게 깨진 계란의 수를 brokenCount에 더합니다.
6. DFS가 끝난 뒤에는 내구도를 반드시 원상복구해야 합니다.
7. 현재 계란은 살아 있지만 다른 모든 계란이 깨져 있으면 아무것도 치지 않고 다음으로 넘어갑니다.
8. N <= 8이므로 완전탐색 + 백트래킹으로 해결할 수 있습니다.
*/
