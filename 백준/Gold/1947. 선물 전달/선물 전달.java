import java.io.*;
/*
* dp[i] = i번 학생이 자기 선물을 받지 않는 경우의 수
* 규칙이 i의 홀짝성에 따라 +1, -1 주어지고 i*dp[i-1]에 앞에 저거 더하기
* */
public class Main {
    static int MOD = 1_000_000_000;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] dp = new int[N+1];
        dp[1] = 0;
        //dp[2] = 1;
        //dp[3] = 2;
        //dp[4] = 9;
        //dp[5] = 44;
        // dp[i] = dp[i-1] * i + (i%2 == 0 ? 1 : -1);
        for(int i = 2; i<=N; i++)
            dp[i] = (int)(((long)dp[i-1] * i) % MOD) + (i%2 == 0 ? 1 : -1);
        System.out.print(dp[N]);
    }
}
