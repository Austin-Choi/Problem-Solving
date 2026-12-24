import java.io.*;
import java.util.*;
// 모노톤 스택일듯
// 자기보다 크거나 같은 빌딩이 나오기 전까지 자기보다 작은 빌딩갯수 세기
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static long read() throws IOException{
        sst.nextToken();
        return (long) sst.nval;
    }

    static class Info{
        int idx;
        long height;
        Info(int i, long h){
            this.idx = i;
            this.height = h;
        }
    }

    public static void main(String[] args) throws IOException{
        int N = (int) read();
        long ans = 0;
        Deque<Info> stack = new ArrayDeque<>();
        // 결과적으로 단조증가스택 만들어야함
        // 작거나 같은건 유지할필요없이 제거
        for(int i = 0; i<N; i++){
            long cur = read();
            while(!stack.isEmpty() && stack.peekFirst().height <= cur)
                stack.pollFirst();
            ans += stack.size();
            stack.addFirst(new Info(i, cur));
        }
        System.out.print(ans);
    }
}
