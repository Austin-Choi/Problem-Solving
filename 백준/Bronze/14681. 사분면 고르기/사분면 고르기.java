import java.util.*;
import java.io.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int x = read();
        int y = read();
        // 1 ++, 2 -+, 3 --, 4 +-
        int ans = 0;
        if(x > 0 && y > 0)
            ans = 1;
        else if(x < 0 && y > 0)
            ans = 2;
        else if(x < 0 && y < 0)
            ans = 3;
        else 
            ans = 4;
        System.out.print(ans);
    }
}