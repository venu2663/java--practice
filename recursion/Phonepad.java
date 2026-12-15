// import java.util.ArrayList;

// public class Phonepad {
//     public static void main(String[] args) {
//         pad("","12");
//         ArrayList<String>result=padlist("", "12");
//         System.out.println(result);
//         System.out.println(padcount("","12"));
        
//     }
//     static void pad(String p,String up){
//         //p is processed and up is unnprocessed 
//         if(up.isEmpty()){
//             System.out.println(p);
//             return;
//         }
//         int digit=up.charAt(0)-'0';
//         for(int i=(digit-1)*3;i<digit*3;i++){
//             char ch=(char)('a'+i);
//             pad(p+ch,up.substring(1));

//         }

//     }
//     static ArrayList<String> padlist(String p,String up){
//         //p is processed and up is unnprocessed 
//         if(up.isEmpty()){
//            ArrayList<String>list=new ArrayList<>();
//            list.add(p);
//            return list;
//         }
//         int digit=up.charAt(0)-'0';
//         ArrayList<String>ans=new ArrayList<>();
//         for(int i=(digit-1)*3;i<digit*3;i++){
//             char ch=(char)('a'+i);
//             ans.addAll(padlist(p+ch,up.substring(1)));

//         }
//         return ans;

//     }
//     static int padcount(String p,String up){
//         //p is processed and up is unnprocessed 
//         if(up.isEmpty()){
//             return 1;
//         }
//         int count=0;
//         int digit=up.charAt(0)-'0';
//         for(int i=(digit-1)*3;i<digit*3;i++){
//             char ch=(char)('a'+i);
//            count=count+padcount(p+ch,up.substring(1));

//         }
//         return count;

//     }
// }
