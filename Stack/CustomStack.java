package Stack;

public class CustomStack {

    protected int[] data;
    private static final int DEFAULT_SIZE=10;
    int top=-1;

    public CustomStack(){
        this(DEFAULT_SIZE);
    }
    
    public CustomStack(int size){
        this.data=new int[size];
    }

    public boolean push(int item){
        if(top==data.length-1){
            System.out.println("Stack is full");
            return false;
        }
        top++;
        data[top]=item;
        return true;
    }
    public boolean isFull(){
        return top==data.length-1;//top is at lasst index
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public int pop() throws Exception{
        if(isEmpty()){
            throw new Exception("cannot pop from empty stack!");
           
        }
        int removed=data[top];
        top--;
        return removed;
        //return data[ptr--];
    }
    public int peek()throws Exception{
        if(isEmpty()){
            // System.out.println("the stack is empty");
            // return -1;
            throw new Exception("cannot peek from empty stack");
        }
        return data[top];
    }
    public void printstack(){
        for(int i=0;i<=top;i++){
            System.out.print(data[i]+ " ");
        }
        System.out.println();
    }

    public static void main(String[] args)throws Exception {
        CustomStack stack=new CustomStack(5);
        stack.push(90);
        stack.push(34);
        stack.push(88);
        stack.push(22);
        stack.push(10);
        
        System.out.println(stack.pop());
        stack.printstack();
         System.out.println(stack.pop());
          System.out.println(stack.pop());
         System.out.println(stack.pop());
          System.out.println(stack.pop());
         System.out.println(stack.pop());


    }

}
