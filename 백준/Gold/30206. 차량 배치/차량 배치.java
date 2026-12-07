import java.io.*;
import java.util.*;
/*
* N개의 지점에서 시작해서 1번까지 가야함
* -> 최단경로 자체가 중요한거니까 1번에서 N개의 지점에 대한 최단경로 1번으로 구하기
* 양방향이고 weight 1로 고정 w=1이니까 그냥 bfs
* 거리마다 도달할 수 있는 지점 수+1를 곱해서 각자 선택 독립적이니까 마지막에 -1(공집합)
* */

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int N,M;
    static ArrayList<Integer>[] g;

    public static void main(String[] args) throws IOException{
        N = read();
        M = read();
        g = new ArrayList[N+1];
        for(int i = 1; i<=N; i++)
            g[i] = new ArrayList<>();

        while(M-- > 0){
            int u = read();
            int v = read();
            g[u].add(v);
            g[v].add(u);
        }

        // cnt[i] = 최단 거리가 i인 정점갯수
        int[] cnt = new int[N+1];
        // dist[i] = 1번 정점에서 i번 정정까지의 거리
        // 방문x는 -1로
        // -- w=1이라 bfs최초 방문시 최단거리 확정이라 거리 비교랑 갱신 필요없음
        int[] dist = new int[N+1];
        Arrays.fill(dist, -1);
        dist[1] = 0;
        // 1번 정점에도 차량배치 가능
        cnt[0] = 1;

        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{1,0});

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int ci = cur[0];
            int cd = cur[1];

            for(int n : g[ci]){
                if(dist[n] != -1)
                    continue;
                dist[n] = cd + 1;
                cnt[cd+1]++;
                q.add(new int[]{n, cd+1});
            }
        }

        long MOD = 1_000_000_007L;
        long ans = 1;
        for(int cc : cnt)
            ans = ans*(cc+1)%MOD;
        System.out.print((ans-1+MOD)%MOD);
    }
}
