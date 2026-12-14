import java.io.*;
/*
* dp[n][i][j] = N-1번째까지 세웠고
* 현재 위치가 n일때 n-2번째 키가 i이고 n-1번째 키가 j일때 가능한 경우의 수의 합
* j>i 이면 j보다 작은 사람만이 설수 있음 -- (j-1)를 곱하고 %MOD
* j<i 이면 j보다 큰 사람만이 설 수 있음 -- (N-n-1-j)를 곱하고 %MOD
* -- 이렇게 하면 n-3 상태가 저장이 안돼서 전이할때 구분할 수 없음
*
* 같은 키를 가진 사람이 없기 때문에 대소 차이를 중점으로 생각하면
* N번째 처리도 그냥 계산해서 표현할수 있기 때문에 상태에서 빠지고
* dp[i][j][k] = 현재 보다 작은 사람의 수가 i, 현재보다 큰 사람의 수가 j 일때,
* 0= 작은학생 둬야함 - 1 = 큰학생둬야함
*
* base condition
* 남은 학생이 없다면 방향 상관없이 배치완료된 상태 1가지임
* dp[0][0][0] = dp[0][0][1] = 1;
*
* 전이
* 1) 더 작은사람 둬야함
* a=[0,i-1] 일때
* dp[i][j][0] += dp[a][i+j-1-a][1]
*
* 2) 더 큰 사람 둬야함
* a=[0,j-1] 일때 a가 큰 사람 수니까 큰사람 두면 원래 작은사람 수에 a 추가되고 총량 항상 i+j-1이니까
* dp[i][j][1] += dp[i+a][i+j-1-i-a][0])
* */
public class Main {
    static int MOD = 1_000_000;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        if(N == 1){
            System.out.print(1);
            return;
        }

        int[][][] dp = new int[N+1][N+1][2];
        dp[0][0][0] = dp[0][0][1] = 1;
        for(int n = 1; n<=N; n++){
            for(int i = 0; i<=n; i++){
                int j = n-i;
                for(int a = 0; a<i; a++)
                    dp[i][j][0] = (dp[i][j][0] + dp[a][i+j-1-a][1]) % MOD;
                for(int a = 0; a<j; a++)
                    dp[i][j][1] = (dp[i][j][1] + dp[i+a][j-1-a][0]) % MOD;
            }
        }

        // 첫번째 학생만 배치한 상태에서 나머지 학생 배치하는 경우의 수 합 구하기
        int ans = 0;
        for(int i = 0; i<N; i++){
            int j = N-1-i;
            ans = (ans + dp[i][j][0] + dp[i][j][1]) % MOD;
        }
        System.out.print(ans);
    }
}
