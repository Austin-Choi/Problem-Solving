import java.io.*;
/*
* 2M-1개의 하루에 자라는 크기 주어지는건 M-1,0...0,0...0,M-1 순서로 읽음
* 날짜별로 M*M 크기의 dp2차원 배열이 주어지고 왼쪽위, 왼쪽, 위쪽 3개 값중 큰 값으로 성장값 구해서 더해주기??
* N이 최대 백만까지 가는데 백만번 700*700 배열을 매번 초기화하고 업뎃하면 느리지않나 --dp아닌거같음
*
* 1 1 2 2
* 1 1 2 2
* 0 1 2 2
* 0 1 2 2
*
* 1 1 1 2
* 1 1 1 2
* 1 1 1 2
* 1 1 1 2
* 항상 위의 값을 따라가는거같은데 -> 차분배열 써서 테두리 성장량만 누적해서 O(NM)
* 0의 갯수 1의 갯수 2의 갯수를 순서대로 입력받는데 값이 감소하지 않아서 구간 나타내기가능
* */

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int M = read();
        int N = read();
        // 뒤집어놓은 ㄱ자 읽는거 쭉 펼치기 구간끝 처리땜에 +1
        int[] diff = new int[2*M];
        for(int n = 0; n<N; n++){
            int zero = read();
            int one = read();
            read();

            // 1 성장구간
            diff[zero]++;
            // 2 성장구간
            diff[zero+one]++;
        }

        // diff는 ㄱ자 성장률 모음이니까 누적함
        for(int i =1 ; i<2*M-1; i++)
            diff[i] += diff[i-1];

        StringBuilder sb = new StringBuilder();
        // 1차원 펴서 2차원 좌표에 대응시키는거 구현해야함
        // j=0 일때는 세로줄 읽기
        // j>0 일때는 위쪽 따라감 M-1+j
        for(int i = 0; i<M; i++){
            for(int j = 0; j<M; j++){
                if(j == 0)
                    sb.append(diff[M-i-1]+1);
                else
                    sb.append(diff[M-1+j]+1);
                sb.append(' ');
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }
}
