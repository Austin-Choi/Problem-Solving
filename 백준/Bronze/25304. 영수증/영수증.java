import java.io.*;
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static long read() throws IOException{
        sst.nextToken();
        return (long) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        long target = read();
        int N = (int) read();
        for(int i = 0; i<N; i++)
            target -= read() * read();
        System.out.print(target == 0 ? "Yes" : "No");
    }
}