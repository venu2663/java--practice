// public class Removeletter {

//     public static void main(String[] args) {
//        System.out.println(skipAppNotApple("cabappledac"));
        
//     }
//     static void skip(String modified,String original){
//         if (original.isEmpty()) {
//             System.out.println(modified);
//             return;
//         }
//         char ch=original.charAt(0);
//         if(ch=='a'){
//             skip(modified,original.substring(1));
//         }else{
//             skip(modified+ch,original.substring(1));
//         }
//     }
//     static String skip(String original){
//         if(original.isEmpty()){
//             return "";
//         }
//         char ch=original.charAt(0);
//         if(ch =='a'){
//             return skip(original.substring(1));
//         }else{
//             return ch+skip(original.substring(1));
//         }
//     }
//     //skip an entire string
//     static String skipApple(String up){
//         if (up.isEmpty()) {
//             return "";           
//         }
//         if (up.startsWith("apple")) {
//             return skipApple(up.substring(5));
//         }else{
//             return up.charAt(0) + skipApple(up.substring(1));
//         }
//     }
//     static String skipAppNotApple(String up){
//         if (up.isEmpty()) {
//             return "";           
//         }
//         if (up.startsWith("app")&& !up.startsWith("apple")) {
//             return skipAppNotApple(up.substring(3));
//         }else{
//             return up.charAt(0) + skipAppNotApple(up.substring(1));
//         }
//     }

// }