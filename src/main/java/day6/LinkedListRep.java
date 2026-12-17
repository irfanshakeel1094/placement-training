package day6;


public class LinkedListRep <T>{
    class Node{
        T data;
        Node next;
        Node(T data){
            this.data = data;
            this.next = null;
        }
    }
    Node top;
    public LinkedListRep(){
        top = null;
    }
    public void push(T data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }
    public void pop(){
        if(top == null) return;
        top = top.next;
    }
    public void peek(){
        if(top == null) return;
        System.out.println(top.data);
    }
    public boolean isEmpty(){
        if(top == null) return true;
        return false;
    }
    public void display(){
        Node temp = top;
        while(temp!= null){
            System.out.print(temp.data+" ");
        }
    }
}