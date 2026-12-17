import java.io.*;
/*
캐릭터 수랑 힘이 양수 백만이지만
캐릭터의 최대 레벨이 N이 50 이하라서
레벨별 캐릭터가 몇개 있는지로 표현하는게 좋을 거 같음
훈련 기간이 D 100이하니까

미리 처음 힘 계산해놓고
dp[d] = 현재까지 고려한 캐릭터들을 최대 d일동안 훈련시켜 얻을 수 있는 추가 힘의 최댓값
i레벨인 캐릭터를 k일동안 훈련시키면
dp[d] = Math.max(dp[d], dp[d-k] + power[i+k] - power[i])
-- 그리고 최대 제한이 걸려있어서 i+k는 N보다 작아야함, k=1, k<=d k++
동일 캐릭터 선택되면 안되니까 내림차순으로
아 이거 배낭dp네
 */
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int N = read();
        int[] count = new int[N];
        int[] power = new int[N];
        for(int i = 0; i<N; i++)
            count[i] = read();
        for(int i = 0; i<N; i++)
            power[i] = read();
        int D = read();

        long ans = 0;
        for(int i = 0; i<N; i++)
            ans += (long) count[i] * power[i];

        int[] dp = new int[D+1];
        //dp[0] = 0;
        //현재 레벨이 i일때 훈련시킬 가능성이 있는 최대 마리 수만큼 반복하기
        //count[i]가 D보다 크면 D만큼밖에 못함
        for(int i = 0; i<N; i++){
            for(int j = 0; j<Math.min(count[i], D); j++){
                for(int d = D; d>=1; d--){
                    for(int k = 1; k<=d && i+k<N; k++){
                        dp[d] = Math.max(dp[d], dp[d-k]+power[i+k]-power[i]);
                    }
                }
            }
        }
        System.out.print(ans + dp[D]);
    }
}
