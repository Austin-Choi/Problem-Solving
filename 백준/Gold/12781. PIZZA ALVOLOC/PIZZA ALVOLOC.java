import java.io.*;
/*
이거 그냥 ccw 아님?
*/
public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException {
        sst.nextToken();
        return (int) sst.nval;
    }

    static int[][] A = new int[4][2];
    static int ccw(int a, int b, int c){
        int abX = A[b][0] - A[a][0];
        int abY = A[b][1] - A[a][1];
        int acX = A[c][0] - A[a][0];
        int acY = A[c][1] - A[a][1];
        return Integer.compare(abX*acY - abY*acX, 0);
    }

    public static void main(String[] args) throws IOException{
        for(int i = 0; i<4; i++)
            A[i] = new int[]{read(), read()};
        System.out.print((ccw(0,1,2) * ccw(0,1,3) < 0 
                && ccw(2,3,0) * ccw(2,3,1) < 0) ? 1 : 0);
    }
}
