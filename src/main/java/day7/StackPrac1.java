package day7;

import java.util.Stack;

public class StackPrac1 {
    static class Node{
        int data;
        Node next;
        Node(int data){this.data = data;}
    }
    static Node top = null;
    static int count =0;
    static void push(int num){
        Node n = new Node(num);
        n.next = top;
        top = n;
        count++;
    }
    static void pop(){
        if(top == null){
            System.out.println("Stack is empty");
        }
        System.out.println("Popped: " +top.data);
        top = top.next;
        count--;
    }
    static void peek(){
        if(top==null) System.out.println("Stack is empty");
        else System.out.println("Top :"+top.data);
    }
    static boolean isEmpty(){
        return top == null;
    }
    static int size() {return count;}
    static void display(){
        if(top == null) System.out.println("Stack is empty");
        Node temp = top;
        while(temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    static void reverse(String arr){
        Stack<Character> stack = new Stack<>();
        for(char c : arr.toCharArray())stack.push(c);
        StringBuilder str = new StringBuilder();
        while(!stack.isEmpty()) str.append(stack.pop());
        System.out.println(str);
    }
    static boolean validparanthesis(String paren){
        Stack<Character> stack = new Stack<>();
        for(char c : paren.toCharArray()){
            if(c == '{' || c == '[' || c == '('){
                stack.push(c);
            }else{
                if(stack.isEmpty()) return false;
                char open = stack.pop();
                if(c == ')' &&  open !='(')return false;
                if(c == '}' && open !='{') return false;
                if(c == ']' && open != '[') return false;
            }
        }return stack.isEmpty();
    }
    static String removeadjacent(String str) {
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            if (stack.isEmpty()) {
                stack.push(c);
            } else {
                char prev = stack.peek();
                if (c == prev) {
                    stack.pop();
                } else stack.push(c);
            }
        }
        StringBuilder s = new StringBuilder();
        while (!stack.isEmpty()) {
            s.append(stack.pop());
        }
        return s.reverse().toString();
//    }
//    static int count =0;
//    static int methos(int n){
//        System.out.println(count);
//        count++;
//        if(count>n){
//            return 0;
//        }return methos(n);
//    }
    }}

