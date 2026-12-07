import java.io.*;
import java.util.*;
/*
* 예제 1이 왜 구역이 2지;
* 0,0에서 시작해서 0,4까지갔다가 1,4-1,5-0,5-4,5-해서 4,0까지 갔다가 ㄹ자로 1,0까지 가면 1구역아님??
* 아 비어있는칸 ㅇ;
* 0일때만
* 아오타 ㅅㅂ; 오늘왜이럼
* */

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int[] di = {-1,0,1,0};
    static int[] dj = {0,1,0,-1};

    public static void main(String[] args) throws IOException{
        int N = read();
        int M = read();
        boolean[][] board = new boolean[N][M];
        for(int i = 0; i<N; i++){
            for(int j = 0; j<M; j++){
                int cur = read();
                if(cur == 1)
                    board[i][j] = true;
            }
        }
        // 방문체크에 숫자로 둬서 아예 한번도 영역으로 세어지지 않은곳은 0
        // 나머지는 넘버링 이어지는 구역은 같은 숫자부여
        int[][] v = new int[N][M];
        int cnt = 1;
        for(int i = 0; i<N; i++){
            for(int j = 0; j<M; j++){
                if(!board[i][j] && v[i][j] == 0){
                    int si = i;
                    int sj = j;
                    Queue<int[]> q = new ArrayDeque<>();
                    q.add(new int[]{si,sj});
                    v[i][j] = cnt;

                    while(!q.isEmpty()){
                        int[] cur = q.poll();
                        int ci = cur[0];
                        int cj = cur[1];

                        for(int d = 0;d<4; d++){
                            int ni = (ci + di[d] + N) % N;
                            int nj = (cj + dj[d] + M) % M;
                            if(!board[ni][nj] && v[ni][nj] == 0){
                                v[ni][nj] = cnt;
                                q.add(new int[]{ni,nj});
                            }
                        }
                    }
                    cnt++;
                }
            }
        }
        System.out.print(cnt-1);
    }
}
