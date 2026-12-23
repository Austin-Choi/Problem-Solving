import java.util.*;
import java.io.*;

public class Main {
    static StreamTokenizer sst = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int read() throws IOException{
        sst.nextToken();
        return (int) sst.nval;
    }

    public static void main(String[] args) throws IOException{
        int[] cnt = new int[7];
        for(int i = 0; i<3; i++){
            cnt[read()]++;
        }
        int three = 0;
        int two = 0;
        int one = 0;
        for(int i = 1; i<= 6; i++){
            if(cnt[i] == 3){
                three = i;
                break;
            }
            else if(cnt[i] == 2){
                two = i;
                break;
            }
            else if(cnt[i] == 1)
                one = Math.max(one, i);
        }

        if(three != 0)
            System.out.print(three*1000 + 10000);
        else if(two != 0)
            System.out.print(two*100 + 1000);
        else
            System.out.print(one * 100);
    }
}