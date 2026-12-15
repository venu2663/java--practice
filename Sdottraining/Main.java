package Sdottraining;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;


public class Main {
    public static Node build(String arr[]){
        if(arr.length == 0 || arr[0].equals("N")){
            return null;
        }
        Node root = new Node (Integer.parseInt(arr[0]));
        Queue <Node> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while(!q.isEmpty() && i< arr.length){
            Node curr = q.poll();
            if(!arr[i].equals("N")){
                curr.left = new Node(Integer.parseInt(arr[i]));
                q.add(curr.left);
                i++;
            }
           
            if( i < arr.length && !arr[i].equals("N")){
                curr.right = new Node(Integer.parseInt(arr[i]));
                q.add(curr.right);
                 i++;
            }
           
        }
        return root;


    }
    public static void preorder(Node root){
        if(root == null)return;
        System.out.println(root.data);
        preorder(root.left);
        preorder(root.right);
    }
    public static void postorder(Node root){
        if(root == null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data);
    }
    public  static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String []s = sc.nextLine().split(" ");
        Node temp = build(s);
        preorder(temp);



    }
    
}
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
    }
}
