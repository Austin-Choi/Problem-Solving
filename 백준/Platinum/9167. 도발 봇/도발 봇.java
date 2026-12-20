import java.io.*;
import java.util.*;
/*
1) 한줄씩 읽고 단어가 몇개 있는지 세서 +2 / 3
2) 재귀로 조롱 만들기 String make(int n)
다른 분류로 확장되는건 재귀 함수, 그냥 저장되어있는건 string 배열로.. enum?
성배 파트는 투포인터로 체킹
자꾸 컴파일 에러나서 그냥 이전 switch문으로 바꿈
enhanced switch expression에서는 switch문 안에서 뭐 값 만들어야 하면 yield 키워드 사용
 */
public class Main {
    // 남은 해야하는 도발횟수
    static int remain;
    // 선택지가 1개인건 상태관리 필요없어서 ENUM에서 제외됨
    enum Type{
        TAUNT(4),
        SENTENCE(3),
        MODIFIED_NOUN(2),
        MODIFIER(2),

        PRESENT_PERSON("steed", "king", "first-born"),
        PAST_PERSON("mother", "father", "grandmother",
                "grandfather", "godfather"),
        NOUN("hamster", "coconut", "duck", "herring",
                "newt", "peril", "chicken", "vole",
                "parrot", "mouse", "twit"),
        PRESENT_VERB("is", "masquerades as"),
        PAST_VERB("was", "personified"),
        ADJECTIVE("silly", "wicked", "sordid", "naughty",
                          "repulsive", "malodorous", "ill-tempered"),
        ADVERB("conspicuously", "categorically", "positively",
                       "cruelly", "incontrovertibly");

        int idx;
        int size;
        String[] words;
        Type(int size){
            this.size = size;
        }
        Type(String... words){
            this.words = words;
            this.size = words.length;
        }

        int next(){
            return idx++ % size;
        }
        String get(){
            return words[next()];
        }
    }

    // TODO : !앞에 대문자처리
    static String taunt(){
        remain--;
        switch (Type.TAUNT.next()){
            case 0 :
                return sentence();
            case 1 :
                return taunt() + " "+ sentence();
            case 2 :
                char[] t = Type.NOUN.get().toCharArray();
                t[0] = Character.toUpperCase(t[0]);
                return new String(t) + "!";
            default :
                return sentence();
        }
    }

    static String sentence(){
        switch (Type.SENTENCE.next()){
            case 0 :
                return pastRel() + " " + nounPhrase();
            case 1 :
                return presentRel() + " " + nounPhrase();
            default :
                return pastRel() + " a " + Type.NOUN.get();
        }
    }

    static String nounPhrase(){
        return "a " + modifiedNoun();
    }

    static String modifiedNoun(){
        if(Type.MODIFIED_NOUN.next() == 0)
            return Type.NOUN.get();
        return modifier() + " " + Type.NOUN.get();
    }

    static String modifier(){
        if(Type.MODIFIER.next() == 0)
            return Type.ADJECTIVE.get();
        return Type.ADVERB.get() + " " + Type.ADJECTIVE.get();
    }

    static String presentRel(){
        return "Your " + Type.PRESENT_PERSON.get() + " " + Type.PRESENT_VERB.get();
    }

    static String pastRel(){
        return "Your " + Type.PAST_PERSON.get() + " " + Type.PAST_VERB.get();
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            StringBuilder sb = new StringBuilder();
            String curLine = br.readLine();
            // 좀 밀리는데
            if(curLine == null)
                break;

            String target = "theholygrail";
            // 성배 현재 idx랑 맞는 단어있으면 +=1
            int idx = 0;
            int cnt = 0;

            StringTokenizer st = new StringTokenizer(curLine);
            StringJoiner sj = new StringJoiner(" ");

            while(st.hasMoreTokens()){
                String token = st.nextToken();
                sj.add(token);

                // 단어 예시 3abc
                boolean isWord = false;
                for(int i = 0; i<token.length(); i++){
                    char c = Character.toLowerCase(token.charAt(i));
                    if(Character.isLowerCase(c))
                        isWord = true;
                    if(idx < target.length() && c == target.charAt(idx))
                        idx++;
                }
                if(isWord)
                    cnt++;
            }

            boolean foundGrail = (idx == target.length());
            remain = (cnt+2)/3;

            // 원본 공백
            sb.append("Knight: ").append(sj).append("\n");
            if(foundGrail){
                sb.append("Taunter: (A childish hand gesture).\n");
                remain--;
            }

            while(remain > 0)
                sb.append("Taunter: ").append(taunt()).append(".\n");
            sb.append("\n");
            System.out.print(sb);
            System.out.flush();
        }
    }
}
