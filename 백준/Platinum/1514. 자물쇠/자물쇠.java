import java.io.*;
import java.util.*;
/*
* 디스크의 숫자는 원형으로 연결되어있고 숫자 감소하는 방향이랑 증가하는 방향으로 돌릴수있다는거임
* 그 증감량이 최대 3이고 인접한 3개
* 이전 상태에서 미래 상태에 영향을 주는건 이전 상태(n-1), 이전 상태의 +1, +2
* 현재가 n이면
* n-1, n, n+1 랑 n-2, n-1, n
* dp[n][i][j] = n-1번째까지 비밀번호를 맞췄고 i가 현재 칸 번호, j가 현재 칸+1번호일때 최소 돌림 횟수 합
*
* 전이
* 최대 3개까지 돌릴수있고 각각 -3~+3만큼 돌려서 전이시킴
* -- 이제 0,9인데 증감방향으로 최소 회전량
* n번째 디스크는 비밀번호와 반드시 일치해야하니까 i,j만 결정하기
*
* 회전량은 어.. 예를 들어 8만큼 증가시키는 것은 3번 해야하지만 2 감소시키면 1번으로 가능
* 0, 1, 2, 3, 4, 5, 6, 7, 8, 9
* 0, 1, 1, 1, 2, 2, 2, 1, 1, 1
* */
public class Main {
    static int INF = Integer.MAX_VALUE/4;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        // 마지막 디스크 돌릴때 더미 디스크 2개 여유분고려
        int[] original = new int[N+2];
        int[] target = new int[N+2];

        char[] t = br.readLine().toCharArray();
        for(int n = 0; n<N; n++)
            original[n] = t[n] -'0';
        t = br.readLine().toCharArray();
        for(int n = 0; n<N; n++)
            target[n] = t[n] -'0';

        // 초기화
        // 아직 처리한 디스크가 없고 n=0, 첫번째 디스크와 2번재 디스크 상태에서 시작
        int[][][] dp = new int[N+1][10][10];
        for(int n = 0; n<=N; n++){
            for(int i = 0; i<10; i++)
                Arrays.fill(dp[n][i], INF);
        }
        dp[0][original[0]][original[1]] = 0;

        int[] cost = {0,1,1,1,2,2,2,1,1,1};
        // 전이
        for(int n = 0; n<N; n++){
            for(int i = 0; i<10; i++){
                for(int j = 0; j<10; j++){
                    if(dp[n][i][j] == INF)
                        continue;
                    int k = original[n+2];
                    // 각 상태에 더해질 증감량 결정
                    // -3~+3으로 하면 한번의 회전만 고려하지만
                    // 0~9로 하면 여러번의 회전 고려가능
                    for(int b = 0; b<10; b++){
                        for(int c = 0; c<10; c++){
                            // n번째 디스크는 비밀번호가 될거니까 a를 따로 안두고 역산
                            int a = (target[n] -i-b-c + 30) % 10;
                            int nj = (j+b+c) % 10;
                            int nk = (k+c) % 10;
                            int cnt = cost[a] + cost[b] + cost[c];
                            dp[n+1][nj][nk] = Math.min(dp[n+1][nj][nk], dp[n][i][j] + cnt);
                        }
                    }
                }
            }
        }

        int ans = INF;
        for(int i = 0; i<10; i++){
            for(int j = 0; j<10; j++){
                ans = Math.min(ans, dp[N][i][j]);
            }
        }
        System.out.print(ans);
    }
}
