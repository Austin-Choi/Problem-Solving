import java.io.*;
/*
* 단순히 모든 칸을 방문하면 되는데 가로세로 모두 짝수인경우가 좀 분기점이 있음
*
* 가로 짝수이고 세로 홀수인 경우
* -> ㄹ자로 모두 방문
* 가로 홀수이고 세로 짝수인 경우
* -> ㄹ자를 90도 회전시키고 위아래를 뒤집은 모양으로 모두 방문
* 가로, 세로 모두 홀수
* -> ㄹ자로 모두 방문
*
* 가로, 세로 모두 짝수
* 1) ㄹ자로 방문하고 마지막에 꼬리 내리기 [n-1][m-1] 빼고 n-1번째 줄 왼쪽 m-1개 전부 뺀것
* 2) 맨 처음 0,0만 빼고 [0] 나머지 방문 안하고 ㄹ자로 방문하기
* 3) 음..
* -> dp같은걸로 방향에 따라 처음 2줄씩 검사할까??? 굳이?
* -> 체스판을 생각하면 한 칸은 반드시 방문 못함 (i+j)%2 == 1일때
* 이때만 모든 값 입력받아서 피해야할 최소값 그 칸 선정하고 2*2영역 잡아서 그 전까지는
* ㄹ로 방문하고 2행 영역 들어와서 2*2전꺼 방문하고 해당 영역 처리하고 그 옆에꺼 처리하고
* 아래 ㄹ로 방문해서 최대합 경로 완성
*
* 2 2 2 2
* 2 2 2 2
* 2 2 2 2
* 2 2 2 2
* */

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int N,M;

    public static void main(String[] args) throws IOException{
        N = read();
        M = read();
        StringBuilder sb = new StringBuilder();

        if(N%2 == 0){
            // 세로,가로 모두 짝수
            // 이거만 모두방문 안되니까 입력받으면서 제외할 칸 찾기
            if(M%2 == 0){
                int min = Integer.MAX_VALUE;
                // 제외좌표 1개
                int mi = 0;
                int mj = 0;
                for(int i = 0; i<N; i++){
                    for(int j = 0; j<M; j++){
                        int val = read();
                        if((i+j)%2 == 1 && val < min){
                            min = val;
                            mi = i;
                            mj = j;
                        }
                    }
                }
                // 제외할 좌표가 들어가는 2*2영역 좌상단좌표
                int row = mi / 2 * 2;
                int col = mj / 2 * 2;
                // 제외할 칸 전까지 ㄹ
                for(int i= 0; i< row; i++){
                    for(int j = 0; j<M; j++){
                        if(j != M-1){
                            if(i%2 == 0)
                                sb.append("R");
                            else
                                sb.append("L");
                        }
                        else
                            sb.append("D");
                    }
                }
                // 제외할 2*2까지 가기
                for(int j = 0; j<col; j+=2){
                    sb.append("DRUR");
                }
                // 기쁨최소칸 빼고 방문
                if(mi%2 == 1)
                    sb.append("RD");
                else
                    sb.append("DR");
                // 2*2 이후 나머지 두행 방문
                for(int j = col+2; j<M; j+=2){
                    sb.append("RURD");
                }
                // 다시 ㄹ자
                for(int i = row +2; i<N; i++){
                    sb.append("D");
                    for(int j = 0; j<M; j++){
                        if(j != M-1){
                            // !!! 다시 ㄹ자 할때는 l,r로해야함
                            if(i%2 == 0)
                                sb.append("L");
                            else
                                sb.append("R");
                        }
                    }
                }
            }
            // 세로 짝수, 가로 홀수
            // ㄹ자를 90도 회전시키고 위아래를 뒤집은 모양으로 모두 방문
            else{
                for(int j = 0; j<M; j++){
                    for(int i = 0; i<N; i++){
                        if(i != N-1){
                            if(j%2 == 0)
                                sb.append("D");
                            else
                                sb.append("U");
                        }
                        else
                            sb.append("R");
                    }
                }
                sb.replace(sb.length()-1, sb.length(), "");
            }
        }
        // 세로 홀수, 가로 홀수 + 세로 홀수, 가로 짝수 -> ㄹ자
        else{
            for(int i = 0; i<N; i++){
                for(int j = 0; j<M; j++){
                    if(j != M-1){
                        if(i%2 == 0)
                            sb.append("R");
                        else
                            sb.append("L");
                    }
                    else
                        sb.append("D");
                }
            }
            sb.replace(sb.length()-1, sb.length(), "");
        }
        System.out.print(sb);
    }
}
