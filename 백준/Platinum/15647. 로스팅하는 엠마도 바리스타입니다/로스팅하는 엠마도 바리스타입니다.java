import java.util.*;
import java.io.*;
/*
* 주어진 그래프는 트리니까
* dp[i] = i를 로스팅시설이 있는 농장이라 할때 이를 루트로 하는 최단거리의 합
* 처음에 1번을 루트로 설정하고 다른 정점이 루트일때의 값을 구하기
* 그리고 부모의 dp값을 이용해서 자식의 dp 계산
* --- re-rooting DP, Bottom up으로 size 계산하고 top-down에서 dp 갱신
* */
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    // N이 최대 30만이라 스택기반 dfs로 구현해야함.
    static int N;
    static int[] parent;
    // i를 루트로 하는 서브트리의 정점 갯수
    static int[] size;
    static int[] weight;
    static int[] order;
    static long[] dp;
    static ArrayList<int[]>[] g;
    // DFS 방문순서랑 부모 관계를 저장함
    static void dfs(){
        Deque<Integer> st = new ArrayDeque<>();
        st.push(1);
        int idx = 0;
        while(!st.isEmpty()){
            int cur = st.pop();
            order[idx++] = cur;
            for(int[] e : g[cur]){
                int n = e[0];
                int w = e[1];
                if(n == parent[cur])
                    continue;
                parent[n] = cur;
                weight[n] = w;
                st.push(n);
            }
        }
    }

    // 아래에서 위로 올라오기 --- order역방향
    static void bottomUp(){
        Arrays.fill(size,1);
        for(int i = N-1; i>0; i--){
            int cur = order[i];
            int p = parent[cur];
            size[p] += size[cur];
            dp[p] += dp[cur] + (long)size[cur] * weight[cur];
        }
    }

    // 위에서 아래로 --- order정방향
    // 루트를 부모에서 자식으로 옮겼을때 거리가 증가하는 정점과 감소하는 정점이 나뉨
    // 부모는 (N-size[cur]개)가 w[cur]만큼 거리가 증가하고,
    // 자식은 size[cur]개가 w[cur]만큼 거리가 감소함
    static void topDown(){
        for(int i = 1; i<N; i++){
            int cur = order[i];
            int p = parent[cur];
            dp[cur] = dp[p] + (long)(N-2*size[cur])*weight[cur];
        }
    }

    public static void main(String[] args) throws IOException{
        N = read();
        parent = new int[N+1];
        size = new int[N+1];
        weight = new int[N+1];
        order = new int[N];
        dp = new long[N+1];
        g = new ArrayList[N+1];
        for(int i = 1; i<=N; i++)
            g[i] = new ArrayList<>();

        for(int i = 0; i<N-1; i++){
            int u = read();
            int v = read();
            int w = read();
            g[u].add(new int[]{v,w});
            g[v].add(new int[]{u,w});
        }

        dfs();
        bottomUp();
        topDown();

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i<=N; i++)
            sb.append(dp[i]).append('\n');
        System.out.print(sb);
    }
}
