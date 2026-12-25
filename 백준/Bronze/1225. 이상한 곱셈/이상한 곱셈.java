import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long ans = 0;
        char[] A = st.nextToken().toCharArray();
        char[] B = st.nextToken().toCharArray();
        for(int i = 0; i<A.length; i++){
            for(int j = 0; j<B.length; j++){
                ans += (long)(A[i] - '0') * (int)(B[j] - '0');
            }
        }
        System.out.print(ans);
    }
}