import java.util.*;
import java.io.*;
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }
    static int N;

    public static void main(String[] args) throws IOException{
        N = read();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        StringBuilder sb = new StringBuilder();
        while(N-- > 0){
            int a = read();
            if(a == 0) {
                if (!pq.isEmpty())
                    sb.append(pq.poll());
                else
                    sb.append(-1);
                sb.append("\n");
            }
            else{
                for(int i = 0; i<a; i++){
                    pq.add(read());
                }
            }
        }
        System.out.print(sb);
    }
}
