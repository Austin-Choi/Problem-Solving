import java.io.*;
/*
* 빨간색이 깔리고 파란색이 위에 올라가는데
* 파란색은 주어진 빨간색 풀 안에서 뽑을수 있고
* 각 위치중 2개중 큰 값이 그 칸의 값이 되고 이렇게 만들어진 n개의 숫자로 만들어진 최대 팰린드롬 만들기
* 마카롱의 종류는 1~9니까 빈도배열 작성해서 가용가능한 숫자 찾기
*
* 가장 바깥쪽 대칭 쌍부터 최대한 큰 숫자로 놓는데 무조건 큰숫자가 아니라
* 나머지 대칭쌍도 팰린드롬 할수 있는 후보군으로 고르기
*
* 대칭 두쌍씩 묶어서
* 목표값 dest, 빨간코크 a, 파란후보 b
* 1) dest == max(a,b)
* 2) dest < max(a,b)
* 3) dest > max(a,b)
* */

public class Main {
    static int N;
    static int[] count = new int[10];
    static int[] board;
    static int[] need = new int[10];

    static boolean can(int a, int b, int dest){
        int rq = 0;
        if(a<dest)
            rq++;
        if(b<dest)
            rq++;
        return count[dest] - rq >= need[dest];
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        char[] temp = br.readLine().toCharArray();
        board = new int[N];


        for(int i = 0; i<N; i++){
            int cur = temp[i] - '0';
            board[i] = cur;
            count[cur]++;
        }

        // 이후 대칭쌍에 필요한 코크 미리 계산
        for(int i = 0; i<N/2; i++){
            int a = board[i];
            int b = board[N-1-i];
            if(a!=b)
                need[Math.max(a,b)]++;
        }

        // N/2
        int[] ans = new int[N];
        for(int i = 0; i<N/2; i++){
            int j = N-1-i;
            int a = board[i];
            int b = board[j];
            int min = Math.max(a,b);
            // 현재 쌍은 더이상 미래의 대칭쌍이아님
            if(a != b)
                need[min]--;

            // k를 dest로 설정할 수 있는지
            for(int k = 9; k>=min; k--){
                if(can(a,b,k)){
                    ans[i] = ans[N-1-i] = k;
                    if(a < k)
                        count[k]--;
                    if(b < k)
                        count[k]--;
                    break;
                }
            }
        }
        // 홀수 중앙처리
        if(N%2 == 1){
            int mid = N/2;
            ans[mid] = board[mid];
            for(int k = 9; k>board[mid]; k--){
                if(count[k] > 0){
                    ans[mid] = k;
                    count[k]--;
                    break;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int a : ans){
            sb.append(a);
        }
        System.out.print(sb);
    }
}
