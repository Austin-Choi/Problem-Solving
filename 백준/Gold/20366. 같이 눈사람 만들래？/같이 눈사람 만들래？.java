import java.io.*;
import java.util.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int N = read();
        long[] A = new long[N];
        for(int i = 0; i<N; i++){
            A[i] = read();
        }
        Arrays.sort(A);
        // 2 3 5 5 9
        // l,r을 1,N-2로 잡고 l+r이랑 l-1+r+1이랑 비교?
        // i,j를 고정하고 그 사이에 있는 눈덩이들로 나머지를 만들어야 키차이가 최소가됨
        long ans = Long.MAX_VALUE/4;
        for(int i = 0; i<N-3; i++){
            for(int j = i+3; j<N; j++){
                long elsa = A[i] + A[j];
                int l = i+1;
                int r = j-1;

                while(l<r){
                    long cur = A[l] + A[r];
                    long diff = Math.abs(cur - elsa);
                    ans = Math.min(ans, diff);
                    if(cur < elsa)
                        l++;
                    else if(cur > elsa)
                        r--;
                    else{
                        System.out.print(0);
                        return;
                    }
                }
            }
        }
        System.out.print(ans);
    }
}
