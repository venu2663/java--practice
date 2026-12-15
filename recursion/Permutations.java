// import java.util.ArrayList;

// public class Permutations {
//     public static void main(String[] args) {
//         permutations("", "abc");
//         ArrayList<String>result=permutationsList("", "abc");
//         System.out.println(result);
//         System.out.println(permutationscount("", "abc"));
      
        
//     }
//     static void permutations(String p,String up){
//         if(up.isEmpty()){
//             System.out.println(p);
//             return;
//         }
//         char ch=up.charAt(0);
//         for(int i=0;i<=p.length();i++){
//             String f=p.substring(0, i);
//             String s=p.substring(i,p.length()); 
//             permutations(f+ch+s ,up.substring(1));
//         }
//     }
//     static ArrayList<String>permutationsList(String p,String up){
//         if(up.isEmpty()){
//             ArrayList<String>ans=new ArrayList<>();
//             ans.add(p);
//             return ans;
//         }
//         char ch=up.charAt(0);
//         ArrayList<String>list=new ArrayList<>();
//         for(int i=0;i<=p.length();i++){
//             String f=p.substring(0, i);
//             String s=p.substring(i,p.length()); 
//            list.addAll(permutationsList(f+ch+s ,up.substring(1)));
//         }
//         return list;
//     }
//     static int permutationscount(String p,String up){
//         if(up.isEmpty()){
//             return 1;
//         }
//         int count=0;
//         char ch=up.charAt(0);
//         for(int i=0;i<=p.length();i++){
//             String f=p.substring(0, i);
//             String s=p.substring(i,p.length()); 
//             count=count+permutationscount(f+ch+s ,up.substring(1));
//         }
//         return count;
//     }
// }



/*this is another method to do permutations without duplicates */
import java.util.*;
public class Permutations
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    String s=sc.next();
	    genper(s.toCharArray(),0,s.length()-1);
	    for(String ele:ts){
	        System.out.print(ele+" ");
	    }
		
	}
	static TreeSet<String>ts=new TreeSet<>();
	static void genper(char[]arr,int start,int end){
	    if(start==end){
	        String out="";
	        for(int i=0;i<arr.length;i++){
	            out=out+arr[i];
	        }
	        ts.add(out);
	    }
	    else{
	        for(int i=start;i<=end;i++){
	            swap(arr,start,i);
	            genper(arr,start+1,end);
	            swap(arr,start,i);
	        }
	    }
	}
	static void swap(char[]arr,int i,int j){
	    char temp=arr[i];
	    arr[i]=arr[j];
	    arr[j]=temp;
	}
}