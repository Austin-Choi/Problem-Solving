import java.io.*;
/*
* 폭탄갯수 <= 박스갯수 <= 20
* dp[i][j] = 열여본 박스갯수가 i이고 사용한 폭탄 갯수가 j일때 모든 박스를 열수있는 확률?
* 열쇠 넣는 모든 경우의 수는 N!
*
* 123, 2번을 폭탄으로 열고 2번에 1번 키가 들어있고 1번 박스에 3번 키가 들어있는 경우면 다열수있음
* 1/3
* 123, 폭탄2개면 2/6 + 3/6 = 5/6
* 1234, 2 1/3 +
*
* 뭔가 폭탄 m개랑 남은 상자 n개가 있을때 열수 있는 확률이 고정되고 거기서 전이할수 있는 걸로 합산해서 확률 구하는 그런거같은데
* 열쇠로 다음걸 열고 열고 하면..
* 1~N의 정점으로 이루어진 그래프에서 연결요소 갯수 세기 : 근데 간선이 무작위인데
*
* dp[i][j] = i개의 정점으로 이루어진 그래프에서 정확히 j개의 사이클이 존재하는 경우의 수
* dp[0][0] = 1
* 새 정점이 들어가는 경우는 1) 새 사이클 생성 2) 기존 사이클에 합류
* 모든 정점 진출 차수가 1이니까 정점갯수 = 간선갯수
* 기존 사이클의 갯수에 i-1 간선 갯수만큼 달아줄수 있으니 곱하기
* dp[i][j] = dp[i-1][j-1] + (dp[i-1][j] * (i-1))
* */
public class Main{
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    static long gcd(long a, long b){
        if(b == 0)
            return a;
        return gcd(b, a%b);
    }

    public static void main(String[] args) throws IOException{
        int N = read();
        int M = read();
        long[][] dp = new long[N+1][M+1];
        dp[0][0] = 1L;

        for(int i = 1; i<=N; i++){
            for(int j = 1; j<=M; j++){
                if(dp[i-1][j-1] == 0 && dp[i-1][j] == 0)
                    continue;
                dp[i][j] = dp[i-1][j-1] + (dp[i-1][j]) * (i-1);
            }
        }

        long a = 0;
        for(int j = 1; j<=M; j++)
            a += dp[N][j];

        long b = 1;
        for(int i = 1; i<=N; i++)
            b *= i;

        long g = gcd(a,b);
        a /= g;
        b /= g;
        System.out.print(a + "/" + b);
    }
}
