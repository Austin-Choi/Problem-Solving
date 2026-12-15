import java.util.*;
import java.io.*;
/*
* N개의 정점이 주어지고 간선은 최대 N/2개 간선 자체가 고정이 아니고 연결될 수도 있는 거임
* 임의의 위치에서 동쪽으로 가면 사이클에 빠질 수 있는 서로 다른 웜홀 연결 조합 갯수 구하기
* 1 1
* 1 1
* 입력은 j,i좌표
* 모든 가능한 N/2개의 간선 경우의 수는 N이 최대 12라 별로 안 큼
* 모든 정점에 대해서 자기 오른쪽에 처음 나오는 정점이 뭔지 알아야 함
* 그리고 간선은 N/2개니까 int[]로 그래프 표현 가능
*
* TC
6
1 1
2 1
1 2
2 2
1 3
2 3
* ans : 9
* */
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    static int N;
    static int[][] vertices;
    static int[] next;
    static int[] pair;
    static int ans = 0;
    // N=12이므로 백트래킹으로 pair에서 아직 연결되지 않은 정점 연결하고
    // 다 연결하면 사이클 확인해서 있으면 ans+=1
    static void bt(int i){
        //이미 연결된 정점이면 스킵
        while(i<N && pair[i] != -1)
            i++;

        // 종료조건
        // 오른쪽으로 한번만 가는게 아니라
        // 한번 빙 돌아와서도 사이클이 발생하는 경우를 탐지해야함
        if(i == N){
            for(int s = 0; s<N; s++){
                int cur = s;
                // 빙 돌리기
                for(int n = 0; n<N; n++){
                    if(next[cur] == -1){
                        cur = -1;
                        break;
                    }
                    cur = pair[next[cur]];
                }
                // 만약 cur가 -1가 아니라면 사이클임
                if(cur != -1){
                    ans++;
                    break;
                }
            }
            return;
        }

        for(int j = i+1; j<N; j++){
            if(pair[j] != -1)
                continue;
            pair[i] = j;
            pair[j] = i;
            bt(i+1);
            pair[i] = -1;
            pair[j] = -1;
        }
    }

    public static void main(String[] args) throws IOException{
        N = read();
        // 입력은 x,y
        vertices = new int[N][2];
        for(int i = 0; i<N; i++)
            vertices[i] = new int[]{read(), read()};

        // y축에 대해서 오름차순, y가 같으면 x에 대해서 오름차순 정렬
        Arrays.sort(vertices, (a,b)->{
           if(a[1] != b[1])
               return a[1] - b[1];
           return a[0] - b[0];
        });

        // 같은 y축에 있는 정점에서 동쪽진행했을때 처음으로 만나는 정점번호 기록
        next = new int[N];
        Arrays.fill(next, -1);
        for(int i = 0; i<N-1; i++){
            // 오타..
            if(vertices[i][1] == vertices[i+1][1])
                next[i] = i+1;
        }

        pair = new int[N];
        Arrays.fill(pair, -1);
        bt(0);
        System.out.print(ans);
    }
}
