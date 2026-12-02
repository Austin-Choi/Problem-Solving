import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] A = new int[3];
        StringTokenizer st = new StringTokenizer(br.readLine());
        int sum = 0;
        for(int i = 0; i<3; i++){
            A[i] = Integer.parseInt(st.nextToken());
            sum += A[i];
        }
        if(sum%3 != 0){
            System.out.print(0);
            return;
        }

        int dest = sum/3;
        Arrays.sort(A);
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{A[0], A[1]});
        boolean[][] v = new boolean[sum+1][sum+1];
        v[A[0]][A[1]] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int ci = cur[0];
            int cj = cur[1];
            int ck = sum - ci-cj;

            if(ci == dest && cj == dest){
                System.out.print(1);
                return;
            }

            int[] stones = {ci,cj,ck};

            for(int i = 0; i<3; i++){
                for(int j = i+1; j<3; j++){
                    if(stones[i] == stones[j])
                        continue;

                    int a = Math.min(stones[i], stones[j]);
                    int b = Math.max(stones[i], stones[j]);
                    
                    int ni = Math.min(2*a, b-a);
                    int nj = Math.max(2*a, b-a);
                    if(v[ni][nj])
                        continue;
                    v[ni][nj] = true;
                    q.add(new int[]{ni,nj});
                }
            }
        }
        
        System.out.print(0);
    }
}
