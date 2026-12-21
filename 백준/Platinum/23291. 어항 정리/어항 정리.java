import java.io.*;
import java.util.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int N,K;
    // 가로세로 N안벗어나니까 N*N으로
    static int[][] board;
    static int[] di = {-1,0,1,0};
    static int[] dj = {0,1,0,-1};
    // 물고기 수가 가장 적은 어항에 물고기 한마리씩 넣기
    static void add(){
        int min = 10001;
        for(int j = 0; j<N; j++)
            min = Math.min(min, board[N-1][j]);

        ArrayList<Integer> t = new ArrayList<>();
        for(int j = 0; j<N; j++)
            if(board[N-1][j] == min)
                t.add(j);

        for(int idx : t)
            board[N-1][idx] += 1;
    }
    // 종료조건 체킹
    static boolean endCheck(){
        int max = 0;
        int min = 10001;
        for(int j = 0; j<N; j++){
            max = Math.max(max, board[N-1][j]);
            min = Math.min(min, board[N-1][j]);
        }
        return max-min <= K;
    }
    // 물고기 개체수 조절. 동시에 일어나야함
    // 빈 board 크기 같은거 만들어서 증감량만 저장하고 한번에 board에 더해서 변경
    static void fishControl(){
        int[][] diff = new int[N][N];
        for(int i = 0; i<N; i++){
            for(int j = 0; j<N; j++){
                if(board[i][j] == 0)
                    continue;

                for(int d = 0; d<4; d++){
                    int ni = i + di[d];
                    int nj = j + dj[d];
                    if(ni < 0 || nj < 0 || ni >= N || nj >= N)
                        continue;
                    if(board[ni][nj] == 0)
                        continue;
                    diff[i][j] += (board[ni][nj] - board[i][j]) / 5;
                }
            }
        }

        for(int i = 0; i<N; i++){
            for(int j = 0; j<N; j++){
                board[i][j] += diff[i][j];
            }
        }
    }
    // 아래로 펼치기
    static void makeFlat(){
        ArrayList<Integer> t = new ArrayList<>();
        for(int j = 0; j<N; j++){
            for(int i = N-1; i>=0; i--){
                //어항 공중에 떠있는 경우 없으므로 break하는게 더 빠를듯?
                if(board[i][j] == 0)
                    break;
                t.add(board[i][j]);
                board[i][j] = 0;
            }
        }
        for(int j = 0; j<N; j++)
            board[N-1][j] = t.get(j);
    }
    /*
    7 : 1 2 3 4 5 6 7 8

    6 : . 1 . . . . . .
    7 : . 2 3 4 5 6 7 8

    6 : . . 2 1 . . . .
    7 : . . 3 4 5 6 7 8

    5 : . . . . 3 2 . .
    6 : . . . . 4 1 . .
    7 : . . . . 5 6 7 8

    한번 굴릴때마다 width와 height 바뀌면서 비교해야할 대상이 바뀜
    */
    static void first(){
        int start = 0;
        int width = 1;
        int height = 1;
        // 아래 받치는게 더커야함 항상
        while(N-start-width >= height){
            for(int i = 0; i<height; i++){
                for(int j = 0; j<width; j++){
                    int r = N-1-i;
                    int c = start+j;
                    int nr = N-1 - width + j;
                    int nc = start + width + i;
                    board[nr][nc] = board[r][c];
                    board[r][c] = 0;
                }
            }

            start += width;
            int t = width;
            width = height;
            height = t+1;
        }
        fishControl();
        makeFlat();
    }
    /*
    가로세로 뒤집기, 두번만 실행하고
    7 : 1 2 3 4 5 6 7 8

    6 : . . . . 4 3 2 1
    7 : . . . . 5 6 7 8

    4 : . . . . . . 6 5
    5 : . . . . . . 3 4
    6 : . . . . . . 2 1
    7 : . . . . . . 7 8
     */
    static void second(){
        int start = 0;
        int width = N/2;
        int height = 1;

        for(int t = 0; t<2; t++){
            for(int i = 0; i<height; i++){
                for(int j = 0; j<width; j++){
                    int r = N-1-i;
                    int c = start+j;

                    int nr = N - 2*height + i;
                    int nc = start + 2*width -1-j;
                    board[nr][nc] = board[r][c];
                    board[r][c] = 0;
                }
            }

            start += width;
            width /= 2;
            height *= 2;
        }
        fishControl();
        makeFlat();
    }

    public static void main(String[] args) throws IOException{
        N = read();
        K = read();
        board = new int[N][N];
        for(int j = 0; j<N; j++){
            board[N-1][j] = read();
        }

        int ans = 0;
        // 무한루프 발생함
        // add min 잘못설정했엇음;
        while(true){
            add();
            
            first();
            if(endCheck())
                break;
            
            second();
            if(endCheck())
                break;
            
            ans++;
        }

        System.out.print(ans+1);
    }
}
