import java.io.*;

/*
* 각자 한번씩 사용해서 minimax
* 한번에 입력받고 정렬해서 하는게 아니고 매번 말할때마다 ai+bj의 최소 최대합이 달라짐.
*
* 3
* 1 1
* 2 2
* 2 2
* 이렇게 하면 어떻게하든 4가 나오는데 그냥 min max로하면 3나옴
*
* 카운팅 배열은 배역의 인덱스 자체가 숫자의 크기 순서를 나타내기 때문에 정렬할 필요가 없음
* -- 문제 조건에서 숫자 값 범위가 1~99이기 때문에 가능
* -- counting sort과 같은 원리
* 인덱스 1부터 순회하면서 등장횟수만큼 출력해 보면 오름차순 정렬과 같은 결과가 나옴.
* */

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int N = read();
        int[] countA = new int[100];
        int[] countB = new int[100];

        StringBuilder sb = new StringBuilder();
        for(int n = 0; n<N; n++){
            // 매번 정렬해서 찾을수도 있긴한데 그러면 시간초과남
            countA[read()]++;
            countB[read()]++;

            // 투포인터 쓸때 count 배열 써야하는데
            // 이때 원본 배열 변경하면안됨
            int[] A = countA.clone();
            int[] B = countB.clone();

            int a = 1;
            int b = 99;
            int ans = 0;
            while(a<100 && b>0){
                if(A[a] == 0){
                    a++;
                    continue;
                }
                if(B[b] == 0){
                    b--;
                    continue;
                }
                int pairCount = Math.min(A[a], B[b]);
                ans = Math.max(ans, a+b);
                A[a] -= pairCount;
                B[b] -= pairCount;
            }
            sb.append(ans).append("\n");
        }
        System.out.print(sb);
    }
}
