import java.io.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int ccw(int[] a, int[] b, int[] c){
        int abX = b[0] - a[0];
        int abY = b[1] - a[1];
        int acX = c[0] - a[0];
        int acY = c[1] - a[1];
        return Integer.compare(abX*acY - acX*abY, 0);
    }

    public static void main(String[] args) throws IOException{
        System.out.print(ccw(new int[]{read(),read()},new int[]{read(),read()},new int[]{read(),read()}));
    }
}
