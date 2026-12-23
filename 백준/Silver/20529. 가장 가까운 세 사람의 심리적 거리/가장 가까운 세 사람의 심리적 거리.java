import java.util.*;
import java.io.*;
/*
mbti는 각 항목에 대해 0,1로 나타낼수 있음 -> 4 digit 비트
각 mbti의 심리적 거리 = Integer.bitcount(a^b)
테케가 50개고 N이 아무리많아도 중복제거하면 많아야 16개임
-> 빈도배열쓰기
cnt[16] = 각 유형의 사람 명수
모든 학생끼리 심리적 거리 구하고 그거 최소 구하면될듯
 */
public class Main {
    static int stoi(String mbti){
        int bitrst = 0;
        char[] t = mbti.toCharArray();

        if(t[0] == 'I')
            bitrst |= 1;
        if(t[1] == 'N')
            bitrst |= (1<<1);
        if(t[2] == 'F')
            bitrst |= (1<<2);
        if(t[3] == 'P')
            bitrst |= (1<<3);

        return bitrst;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        while(T-- > 0){
            // 0 = e,s,t,j  1 = i,n,f,p
            // ESTJ, ESTP, ESFJ, ESFP
            // ENTJ, ENTP, ENFJ, ENFP
            // ISTJ, ISTP, ISFJ, ISFP
            // INTJ, INTP, INFJ, INFP
            int[] count = new int[16];
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int n = 0; n<N; n++)
                count[stoi(st.nextToken())]++;

            int best = 17;
            for(int i = 0; i<16; i++){
                // i==j가 될때 고려해야함
                if(count[i] == 0)
                    continue;
                count[i]--;
                for(int j = 0; j<16; j++){
                    if(count[j] == 0)
                        continue;
                    count[j]--;
                    for(int k = 0; k<16; k++){
                        if(count[k] == 0)
                            continue;
                        int a = Integer.bitCount(i^j);
                        int b = Integer.bitCount(j^k);
                        int c = Integer.bitCount(i^k);
                        best = Math.min(best, a+b+c);
                    }
                    count[j]++;
                }
                count[i]++;
            }
            sb.append(best).append("\n");
        }
        System.out.print(sb);
    }
}
