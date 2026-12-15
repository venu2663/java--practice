package LinkedList;

public class Dll {
    Node head;
    public void insertfirst(int val){
        Node node=new Node(val);
        node.next=head;
        node.prev=null;
        if(head!=null){
            head.prev=node;

        }
        head=node;


    }
    public void insertlast(int val){
        Node node=new Node(val);
        if(head==null){
            head=node;
            head.prev=null;

        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=node;
        node.prev=temp;
        node.next=null;

        
    }
    public void insert(int after,int val){
        Node p=find(after);
        if(p==null){
            System.out.println("does not exist");
            return;
        }

        Node node=new Node(val);
        node.next=p.next;
        node.prev=p;
        p.next=node;
        if(node.next!=null){
             node.next.prev=node;
        }

    }


    public Node find(int value){
        Node node=head;
        while(node!=null){
            if(value==node.val){
                return node;
            }
            node=node.next;
        }
        return null;
    }
    public void display(){
        Node node=head;
        Node last=null;
        while(node!=null){
            System.out.print(node.val+"->");
            last=node;
            node=node.next;
        }
        System.out.println();

        System.out.println("print in reverse");
         while(last!=null){
            System.out.print(last.val+"<-");
            last=last.prev;
        }
        System.out.println("start");
    }


    private class Node{
        int val;
        Node next;
        Node prev;

        public Node(int val){
            this.val=val;
        }
        public Node(int val,Node next,Node prev){
            this.val=val;
            this.next=next;
            this.prev=prev;
        }
    }
}
