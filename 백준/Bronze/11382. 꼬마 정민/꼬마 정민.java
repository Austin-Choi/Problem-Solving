import java.util.*;
import java.io.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static long read() throws IOException{
        sst.nextToken();
        return (long) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        long sum = 0;
        for(int i = 0; i<3; i++)
            sum += read();
        System.out.print(sum);
    }
}