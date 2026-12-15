package Stack;

public class CircularQueue {
     protected int []data;
    private static final int DEFAULT_SIZE=10;
    int end=0;
    int front=0;
    private int size=0;

    public CircularQueue(){
        this(DEFAULT_SIZE);
    }
    
    public CircularQueue(int size){
        this.data=new int[size];
    }
    public boolean isFull(){
        return size==data.length;//top is at lasst index
    }
    public boolean isEmpty(){
        return size==0;
    }
    public boolean insert(int item){
        if(isFull()){
            return false;
        }
        data[end++]=item;
        end=end%data.length;
        size++;
        return true;
    }
    public int remove()throws Exception{
        if(isEmpty()){
            throw new Exception("queue is empty");
        }
        int removed=data[front++];
        front=front%data.length;
        size--;
        return removed;


    }
    public int front()throws Exception{
        if(isEmpty()){
            throw new Exception("queue is empty");
        }
        return data[front];
    }
    public void display(){
        // for(int i=front;i<end;i++){
        //     System.out.print(data[i]+"<-");
        // }
        // System.out.println("END");
        int i=front;
        do{
            System.out.println(data[i]);
            i++;
            i%=data.length;

        }while(i!=end);
        System.out.println("END");

    }
    public static void main(String[] args)throws Exception{
        CircularQueue queue=new CircularQueue();
         queue.insert(3);
        queue.insert(6);
        queue.insert(5);
        queue.insert(8);
        queue.insert(1);
        queue.display();
        System.out.println(queue.remove());
        queue.insert(133);
        queue.display();

    }
}
