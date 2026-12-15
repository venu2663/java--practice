package Stack;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Inbuiltexamples {
    public static void main(String[] args) {
        // Stack<Integer>stack=new Stack<>();
        // stack.push(8);
        // stack.push(90);
        // stack.push(34);
        // stack.push(88);
        // stack.push(22);
        // stack.push(10);

        // stack.pop();  

        // System.out.println(stack);

        // while(!stack.isEmpty()){
        //     System.out.println(stack.pop());
        // }
        // Queue<Integer>queue=new LinkedList<>();
        // queue.add(3);
        // queue.add(8);
        // queue.add(4);
        // queue.add(7);
        // queue.add(88);
        

        // System.out.println(queue);
        // queue.remove();
        // System.out.println(queue);
        // System.out.println(queue.peek());
        // System.out.println(queue.contains(8));
        // System.out.println(queue.poll());
        // System.out.println(queue);
        Deque<Integer>deque=new ArrayDeque<>();
        deque.add(88);
        deque.add(17);
        deque.add(27);
        deque.addFirst(78);
        deque.removeFirst();
        System.out.println(deque);



    }
    
}
