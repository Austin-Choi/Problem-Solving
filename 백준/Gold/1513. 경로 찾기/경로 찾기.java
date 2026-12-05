import java.io.*;
/*
* 1-based 좌표, 동남 2개방향 이동
* 칸을 방문했는데 오락실이라면 현재 칸 오락실보다 가장 최근에 방문한 오락실 번호가 작아야 전이 가능
* 필요한 정보 -- i,j 좌표, 마지막으로 방문한 오락실 번호, 방문한 오락실 갯수
* */

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int MOD = 1_000_007;

    public static void main(String[] args) throws IOException{
        int N,M,C;
        N = read();
        M = read();
        C = read();
        int[][] board = new int[N][M];
        for(int i = 1; i<=C; i++){
            int r = read();
            int c = read();
            board[r-1][c-1] = i;
        }

        // 현재 칸이 i,j이고 마지막으로 방문한 오락실의 번호가 c이고 이제까지 방문한 오락실 갯수
        int[][][][] dp = new int[N][M][C+1][C+1];
        int sc = board[0][0];
        if(sc != 0)
            dp[0][0][sc][1] = 1;
        else
            dp[0][0][0][0] = 1;

        // dp 동남 전이
        for(int i = 0; i<N; i++){
            for(int j = 0; j<M; j++){
                if(i == 0 && j == 0)
                    continue;

                int cur = board[i][j];
                // 마지막 방문한 오락실별로 전부 체크하기
                for(int last = 0; last<=C; last++){
                    for(int k = 0; k<=last; k++){
                        int sum = 0;
                        if(i>0)
                            sum += dp[i-1][j][last][k];
                        if(j>0)
                            sum += dp[i][j-1][last][k];
                        // 경로 없으면 전이할필요없음
                        if(sum == 0)
                            continue;

                        if(cur == 0)
                            dp[i][j][last][k] = sum % MOD;
                        else if(last < cur)
                            dp[i][j][cur][k+1] = (dp[i][j][cur][k+1] + sum) % MOD;
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        // 방문갯수별 출력
        for(int k = 0; k<=C; k++){
            int sum = 0;
            // 근데 last를 0부터 굳이 할 필요가없음
            // 오름차순으로 오락실 번호 방문하니까 마지막 방문 번호는 방문 갯수 이상일때로 제한?
            for(int last = k; last<=C; last++)
                sum = (sum + dp[N-1][M-1][last][k]) % MOD;
            sb.append(sum).append(" ");
        }
        System.out.print(sb);
    }
}
