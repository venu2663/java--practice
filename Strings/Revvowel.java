package Strings;
import java.util.*;


public class Revvowel {
  public static boolean isvo(char c){
    if(c=='a' || c=='e'||c=='i'||c=='o'||c=='u') return true;
    return false;
  }
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    char arr[]=s.toCharArray();
    int i=0;
    int j=arr.length-1;
    // while(i<j){
    //   if(!isvo(arr[i]) && !isvo(arr[j])){
    //     i++;
    //     j--;
    //     continue;
    //   }
    //   if(isvo(arr[i]) && isvo(arr[j])){
    //     char temp=arr[i];
    //     arr[i]=arr[j];
    //     arr[j]=temp;
    //     i++;
    //     j--;
    //     continue;
    //   }
    //   if(isvo(arr[i])){
    //     j--;
    //   }
    //   if(isvo(arr[j])) i++;
    // }
    // System.out.println(new String(arr));
    while(i<j){
      while(i<j ){
        if(!isvo(arr[i])){
          i++;

        }else{
          break;
        }

      }
      while(i<j ){
        if(!isvo(arr[j])){
          j--;

        }else{
          break;
        }

      }
      if(i<j){
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
        j--;
      }
    }
    String s3 = new String(arr);
    System.out.println(s3);
    
  }
  
}
