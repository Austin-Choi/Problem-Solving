import java.util.*;
import java.io.*;
/*
* 턴 단위로 처리하되 각 말 시뮬레이팅해서 규칙대로 옮기고 말 하나 옮길때마다 한 칸에 4개 이상 쌓이는 칸이 있는지 확인
* 보드 크기는 최대 12*12, 말 갯수 최대는 10개
* 북동남서 이동, 처음에 정해져있음.
* 보드 칸마다 deque로 구성하고 넣는 방향은 일정하게 넣고 방향을 반대로 바꿀때 빼는 방향만 달라지게
* */
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }
    static int N,K;
    // 1 동 2 서 3 북 4 남
    static int[] di = {0,0,-1,1};
    static int[] dj = {1,-1,0,0};
    static class Mal{
        int i;
        int j;
        // 방향 반전은 xor로 ^= 1
        int dir;
        Mal(int i, int j, int dir){
            this.i = i;
            this.j = j;
            this.dir = dir;
        }
    }
    // 흰색 0, 빨간색 1, 파란색 2
    static int[][] boardColor;
    static Mal[] mals;
    static ArrayList<Mal>[][] board;

    // k번 말 움직이고 그 목적지에 4개 이상의 말이 쌓여있는지 반환
    static boolean move(int k){
        Mal cur = mals[k];
        int ni = cur.i + di[cur.dir];
        int nj = cur.j + dj[cur.dir];

        boolean isBlue = (ni < 0 || nj < 0 || ni >= N || nj>= N) || (boardColor[ni][nj] == 2);
        /*
        * 다음 위치가 파란색이거나 다음위치가 보드 밖이면 파란색 규칙 적용
        * 선택된 말의 이동방향을 반대로 하고 한칸 이동.
        * 이동했을때 칸이 또 isBlue면 그대로있음.
        * */
        if(isBlue){
            cur.dir ^= 1;
            ni = cur.i + di[cur.dir];
            nj = cur.j + dj[cur.dir];
            // 목적지가 파란색이거나 또 밖이면 아무것도안함
            if((ni < 0 || nj < 0 || ni >= N || nj>= N) || (boardColor[ni][nj] == 2))
                return false;
        }

        // 움직일 리스트 뽑아낼때 복사본으로 뽑아야함
        // sublist는 원본 리스트의 일부를 참조하는 view를 반환하기 때문
        int idx = board[cur.i][cur.j].indexOf(cur);
        List<Mal> moving = new ArrayList<>(board[cur.i][cur.j].subList(idx, board[cur.i][cur.j].size()));
        // 제거
        board[cur.i][cur.j].subList(idx, board[cur.i][cur.j].size()).clear();

        // 빨간색이면 이동시키고 반대로 방향 바꿈
        if(boardColor[ni][nj] == 1)
            Collections.reverse(moving);

        // 목적지에 말 추가하고 이동한 말 좌표갱신
        board[ni][nj].addAll(moving);
        for(Mal m : moving){
            m.i = ni;
            m.j = nj;
        }

        return board[ni][nj].size() >= 4;
    }

    public static void main(String[] args) throws IOException{
        N = read();
        K = read();
        // 흰색 0, 빨간색 1, 파란색 2
        boardColor = new int[N][N];
        for(int i = 0; i<N; i++){
            for(int j = 0; j<N; j++){
                boardColor[i][j] = read();
            }
        }
        // 근데 deque로 하면 매번 다빼고 다넣고 해야할거같은데
        // 매번 보드탐색말고 말 기준으로 정보갱신
        mals = new Mal[K+1];
        board = new ArrayList[N][N];
        for(int i = 0; i<N; i++){
            for(int j = 0; j<N; j++){
                board[i][j] = new ArrayList<>();
            }
        }

        for(int k = 1; k<=K; k++){
            int i = read()-1;
            int j = read()-1;
            int dir = read()-1;
            // !!!! 객체 따로 생성하면 indexOf 제대로 동작 안함
            Mal m = new Mal(i,j,dir);
            board[i][j].add(m);
            mals[k] = m;
        }

        for(int turn = 1; turn <= 1000; turn++){
            for(int cm = 1; cm <= K; cm++){
                if(move(cm)){
                    System.out.print(turn);
                    return;
                }
            }
        }
        System.out.print(-1);
    }
}
