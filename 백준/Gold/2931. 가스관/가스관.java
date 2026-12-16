import java.io.*;
import java.util.*;
/*
북동남서로 흐를수 있고 각 가스관을 맞닿는 부분을 북동남서(0123)으로 표현하면
|    -    +        1    2    3    4
0,2  1,3  0,1,2,3  1,2  0,1  0,3  2,3
비트로 표현하면 놓는 방향과 열린 구멍 위치에 따라 놓을수 있는지 없는지로 결정됨
현재 열린 구멍들중 (이전 방향+2)%4 뺀 나머지가 다음 갈 수 있는 방향
-> 이전 방향이란건 이전 선택에서 선택한 진행 방향
예를 들어 남쪽을 선택해서 진행했으면 다음 선택에서 북쪽으로 오면 안됨

칸이 최대 25*25이므로 모든 빈칸의 인접한 4칸을 보고
4칸중 .이면 스킵하고 아니라면 나한테 열린 칸이 뭔지 보고 그걸 비트마스크로 누적해서 함

기존 파이프의 열린 방향이 빈칸을 향한다면 해당 빈칸은 지워진 블록위치라서
따로 경로탐색 백트래킹 불필요

인접한 칸 방향를 d라하고 그 인접칸이 빈칸이 아니면
만약 그게 M,Z라면 +라고 생각해야하고 -> 문제조건에서 피해지니까 M,Z도 거르기
(1<<((d+2)%4)) 가 해당 조각 비트마스크에 포함되어있는지 보고 포함되어있다면 cur에 OR로 (1<<d) 누적
만약 cur에 누적된 횟수가 2 이상이라면 해당 1-based 좌표와 cur로 만들어진 비트마스크 pipes와 비교해서
무슨 모양인지 출력하기
*/
public class Main {
    // 북동남서
    static int[] di = {-1,0,1,0};
    static int[] dj = {0,1,0,-1};
    // |    -    +        1    2    3    4
    static int[] pipes = {
            1|(1<<2), (1<<1)|(1<<3), 1|(1<<1)|(1<<2)|(1<<3),
            (1<<1)|(1<<2), 1|(1<<1), 1|(1<<3), (1<<2)|(1<<3)
    };
    static char[] actualPipes = {'|','-','+','1','2','3','4'};
    static Map<Character, Integer> m = new HashMap<>();
    static int[][] board;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        for(int i = 0; i<7; i++){
            m.put(actualPipes[i], i);
        }

        board = new int[R][C];
        // 빈칸은 -1, 나머지 m.get(t[0]), M,Z는 20
        for(int i = 0; i<R; i++){
            char[] t = br.readLine().toCharArray();
            for(int j = 0; j<C; j++){
                if(t[j] == '.')
                    board[i][j] = -1;
                else if(t[j] == 'M' || t[j] == 'Z')
                    board[i][j] = 20;
                else
                    board[i][j] = m.get(t[j]);
            }
        }

        StringBuilder sb = new StringBuilder();
        outer:
        for(int i = 0; i<R; i++){
            for(int j = 0; j<C; j++){
                if(board[i][j] != -1)
                    continue;

                int cur = 0;
                int cnt = 0;
                for(int d = 0; d<4; d++){
                    int ni = i + di[d];
                    int nj = j + dj[d];
                    if(ni < 0 || nj < 0 || ni >= R || nj >= C)
                        continue;

                    int toOpen = (d+2)%4;
                    if(board[ni][nj] != -1 && board[ni][nj] != 20){
                        int nextPipe = pipes[board[ni][nj]];
                        if((nextPipe & (1<<toOpen)) != 0){
                            cnt++;
                            cur |= (1<<d);
                        }
                    }
                }

                if(cnt >= 2){
                    sb.append(i+1).append(" ");
                    sb.append(j+1).append(" ");
                    for(int n = 0; n<7; n++){
                        if(pipes[n] == cur){
                            sb.append(actualPipes[n]);
                            break outer;
                        }
                    }
                }
            }
        }
        System.out.print(sb);
    }
}
