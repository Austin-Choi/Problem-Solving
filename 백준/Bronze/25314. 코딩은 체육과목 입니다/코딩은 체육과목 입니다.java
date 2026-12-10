import java.io.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int N = read();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<N/4; i++)
            sb.append("long ");
        sb.append("int");
        System.out.print(sb);
    }
}
