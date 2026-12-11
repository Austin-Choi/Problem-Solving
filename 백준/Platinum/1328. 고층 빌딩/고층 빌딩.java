import java.io.*;
/*
* 왼쪽과 오른쪽에서 보이는 빌딩의 수는 오름차순일거고 값 자체는 안 주어짐
* dp[n][i][j] = n개의 빌딩을 배치하고 왼쪽 오름차순 빌딩 갯수 i개이고 오른쪽 오름차순 빌딩 갯수 j개일때 가능한 경우의 수?
* 빌딩을 하나씩 추가하면서 전이하고 기존 빌딩들의 가시성에 영향을 미치지 않으려면 가장 낮은 빌딩을 추가해야함
* 가능한 위치는 현재 n+1개이고 양쪽 맨끝을 제외하면 n-1개
*
* 현재 n-1 그다음 n
* 왼끝 + 오른끝 + 그외 사이사이
* dp[n][l][r] = dp[n-1][l-1][r] + dp[n-1][l][r-1] + dp[n-1][l][r] * (n-2)
* */
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    static int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException{
        int N = read();
        int L = read();
        int R = read();
        int[][][] dp = new int[N+1][L+1][R+1];
        dp[1][1][1] = 1;
        // 불가능 상태 : 가장 높은 빌당 하나만 중복되므로
        // l+r > n+1 이면 안됨
        // l+r-1 <= n 이어야 함 항상
        // 그냥 <=L, <=R 해도 되지만 최적화
        for(int n = 2; n<=N; n++){
            for(int l = 1; l<=Math.min(L, n); l++){
                for(int r = 1; r<=Math.min(R, n-(l-1)); r++){
                    dp[n][l][r] = (int)((dp[n-1][l-1][r]
                            + dp[n-1][l][r-1]
                            + (long)dp[n-1][l][r] * (n-2)) % MOD);
                }
            }
        }
        System.out.print(dp[N][L][R]);
    }
}