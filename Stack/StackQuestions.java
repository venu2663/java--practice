package Stack;
import java.util.Arrays;
import java.util.Stack;

public class StackQuestions {
    public static void main(String[] args) {
        // Stack <Integer>stack=new Stack<>();
        // stack.push(5);
        // System.out.println(stack.pop());

    }
    //this one is for insert efficient 
    // class QueueusingStack{
    //     private Stack<Integer>first;
    //     private Stack<Integer>second;

    //     public QueueusingStack(){
    //         first=new Stack<>();
    //         second=new Stack<>();
    //     }
    //     public void add(int item){
    //         first.push(item);
    //     }
    //     public int remove()throws Exception{
    //         while(!first.isEmpty()){
    //             second.push(first.pop());
    //         }
    //         int removed=second.pop();
    //         while(!second.isEmpty()){
    //             first.push(second.pop());
    //         }
    //         return removed;
    //     }
    //     public int peek()throws Exception{
    //         while(!first.isEmpty()){
    //             second.push(first.pop());
    //         }
    //         int peeked=second.peek();
    //         while(!second.isEmpty()){
    //             first.push(second.pop());
    //         }
    //         return peeked;

    //     }
    //     public boolean isEmpty(){
    //         return first.isEmpty();
    //     }
    // }
//    public class TwoStacks{
//     Static int twoStacks(int x,int[]a,int[]b){
//         return twoStacks(x,a,b,0,0)-1;
//     }
//     private static int twoStacks(int x,int[]a,int[]b,int sum,int count){
//         if(sum >x){
//             return count;
//         }
//         if(a.length==0||b.length==0){
//             return count;
//         }
//         int ans1=twoStacks(x,Arrays.copyOfRange(a, 1, a.length),b,sum+a[0],count+1);
//         int ans2=twoStacks(x,a,Arrays.copyOfRange(b, 1, b.length),sum+a[0],count+1);
//         return Math.max(ans1,ans2);

//     }
//    }
}
