public class Ascii {
    public static void main(String[] args) {
    //     char ch='a';
    //    // System.out.println((char)(ch+1));
    //    System.out.println(ch+1);
    subseqAscii("", "abc");
    // System.out.println(subseqretAscii("", "abc"));

    }
    static void subseqAscii(String p,String up){
        //p is processed and up is unprocesssed
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch=up.charAt(0);
        subseqAscii(p+ch,up.substring(1));
        subseqAscii(p, up.substring(1));
        subseqAscii(p+(ch+0), up.substring(1));
    }
    //  static ArrayList<String> subseqretAscii(String p,String up){
    //     if(up.isEmpty()){
    //         ArrayList<String>list=new ArrayList<>();
    //         list.add(p);
    //         return list;
    //     }
    //     char ch=up.charAt(0);
    //     ArrayList<String>first= subseqretAscii(p+ch, up.substring(1));
    //     ArrayList<String>second= subseqretAscii(p, up.substring(1));
    //     ArrayList<String>third= subseqretAscii(p+(ch+0), up.substring(1));
    //     first.addAll(second);
    //     first.addAll(third);
    //     return first;

    // }
}
