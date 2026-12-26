import java.util.*;
import java.io.*;
/*
정점갯수 N, 간선갯수 M,L 요청수
양방향 그래프이고 다 이어진건 아닐수있음
L은 도착해야하는 정점 번호, 도착해야하는 시각 으로 구성

아무 정점에서나 시작할 수 있고 정점수가 최대 100개니까 플로이드로 전처리해놓고
-> 오름차순 정렬해서 이분그래프 생성할때 간선 방향

dfs로 다음 정점이 비거나 
기존에 n이랑 매칭된 왼쪽 정점이 다른 오른쪽 정점이랑 매칭될수있다면
양보하는 방식으로 전부 비교해보는 식으로 증가경로찾기
-> 이러면 최대매칭수 구할수 있으므로 L에서 빼면될듯
*/
public class Main{
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    static int N,M,L;
    static int[][] g;
    static int INF = Integer.MAX_VALUE/4;
    static ArrayList<Integer>[] bg;
    static int[] match;
    static boolean[] v;
    static boolean dfs(int cur){
        for(int n : bg[cur]){
            if(v[n])
                continue;
            v[n] = true;
            if(match[n] == -1 || dfs(match[n])){
                match[n] = cur;
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws IOException{
        StringBuilder sb = new StringBuilder();
        while(true){
            N = read();
            M = read();
            L = read();
            if(N == 0 && M == 0 && L == 0)
                break;

            g = new int[N][N];
            for(int i = 0; i<N; i++) {
                Arrays.fill(g[i], INF);
                g[i][i] = 0;
            }

            for(int m = 0; m<M; m++){
                int u = read();
                int v = read();
                int c = read();
                g[u][v] = c;
                g[v][u] = c;
            }

            for(int k = 0; k<N; k++){
                for(int i = 0; i<N; i++){
                    for(int j = 0; j<N; j++){
                        if(g[i][k] == INF || g[k][j] == INF)
                            continue;
                        g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                    }
                }
            }

            int[][] requests = new int[L][2];
            for(int l = 0; l<L; l++)
                requests[l] = new int[]{read(), read()};
            Arrays.sort(requests, Comparator.comparingInt(a->a[1]));

            // 이분그래프는 방향그래프, 요청을 정점으로 생각함
            bg = new ArrayList[L];
            for(int i = 0; i<L; i++){
                bg[i] = new ArrayList<>();
            }
            for(int i = 0; i<L; i++){
                for(int j = i+1; j<L; j++){
                    if(requests[j][1] - requests[i][1] >= g[requests[i][0]][requests[j][0]])
                        bg[i].add(j);
                }
            }

            int ans = 0;
            match = new int[L];
            Arrays.fill(match, -1);
            for(int i = 0; i<L; i++){
                v = new boolean[L];
                if(dfs(i))
                    ans++;
            }
            sb.append(L-ans).append("\n");
        }
        System.out.print(sb);
    }
}