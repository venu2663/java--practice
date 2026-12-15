package LinkedList;

public class LL {
    private Node head;
    private Node tail;
    private int size;

    public LL(){
        this.size=0;

    }
    public void insertfirst(int val){
        Node node=new Node(val);
        node.next=head;
        head=node;

        if(tail==null){
            tail=head;

        }
        size++;
    }
    public void insertLast(int val){
        if(tail==null){
            insertfirst(val);
            return;
        }
        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++;
    }
    public void insert(int val,int index){
        if(index==0){
            insertfirst(val);
            return;
        }
        if(index==size){
            insertLast(val);
            return;
        }
        Node temp=head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        Node node=new Node(val, temp.next);
        temp.next=node;
        size++;

    }
    public void insertRec(int val,int index){
        head=insertRec(val, index, head);

    }
    private Node insertRec(int val,int index,Node node){
        if(index==0){
            Node temp=new Node(val,node);
            size++;
            return temp;

        }
        node.next=insertRec(val,index--,node.next);
        return node;
    }

    public int deleteFirst(){
        int val=head.value;

        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return val;

    }
    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        Node secondLast=get(size-2);
        int val=tail.value;
        tail=secondLast;
        tail.next=null;
        return val;
        
    }
    public int deleteatIndex(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;

        return val;
    }
    public Node find(int val){
        Node node=head;
        while(node!=null){
            if(val==node.value){
                return node;
            }
            node=node.next;
        }
        return null;
    }
    public Node get(int index){
        Node node=head;
        for(int i=0;i<index;i++){
            node=node.next;
        }
        return node;

    }
    public  void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.value +"-> ");
            temp=temp.next;

        }
        System.out.println("END");
    }
    private class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value=value;
        }
        public Node(int value,Node next){
            this.value=value;
            this.next=next;
        }
    }
    



    //questions 
    public void duplicates(){
        Node node =head;
        while(node.next!=null){
            if(node.value == node.next.value){
                node.next=node.next.next;
                size--;
            }else{
                node=node.next;
            }
        }
        tail =node;
        tail.next=null;
    }
    public static LL merge(LL first,LL second){
        Node f=first.head;
        Node s=second.head;

        LL ans=new LL();
        while(f!=null && s!=null){
            if(f.value < s.value){
                ans.insertLast(f.value);
                f=f.next;
            }else{
                ans.insertLast(s.value);
                s=s.next;
            }
        }

        while(f!=null){
            ans.insertLast(f.value);
            f=f.next;
        }
        while(s!=null){
            ans.insertLast(s.value);
            s=s.next;
        }
        return ans;

    }
    // linked list cycle detection
    public boolean hascycle(Node head){
        Node fast=head;
        Node slow=head;

        while(fast!=null && fast.next!= null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }

    //length of the cycle
        public int cyclelen(Node head){
        Node fast=head;
        Node slow=head;
        

        while(fast!=null && fast.next!= null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast == slow){
                Node temp=slow;
                int length=0;
                do{
                    length++;
                    temp=temp.next;
                }while(temp != slow);
                return length;
               
            }
        }
        return 0;
    }
    //happy nunber
    public boolean ishappy(int n){
        int slow=n;
        int fast=n;
        
        do{
            slow =findsq(slow);
            fast=findsq((findsq(fast)));
        }while(slow!=fast);
        
        if(slow==1){
            return true;
        }
        return false;

    }

    private int findsq(int n){
        int ans=0;
        while(n>0){
            int rem=n%10;
            ans+= rem*rem;
            n=n/10;
        }
        return ans;
    }
    public Node getmid(){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }



     
    public static void main(String[] args) {
        // // for duplicates question
        // LL list=new LL();
        // list.insertLast(1);
        // list.insertLast(1);
        // list.insertLast(1);
        // list.insertLast(3);
        // list.insertLast(3);
        // list.insertLast(5);
        // list.display();
        // list.duplicates();
        // list.display();

        // //for merge question
        LL first=new LL();
        LL second=new LL();

        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);

        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(8);
        second.insertLast(9);
        second.insertLast(15);

        LL res = merge(first,second);
        res.display();
        Node mid=res.getmid();
        System.out.println(mid.value);

    }
    
}
