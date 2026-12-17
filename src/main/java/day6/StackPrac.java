package day6;

import java.util.Arrays;
import java.util.Stack;

public class StackPrac {
    static int[] stack;
    static int top =-1;
    public static void main(String[] args) {
        push(4);
        push(5);
        push(7);
        for(int i =top; i>=0;i--){
            System.out.print(stack[i]+" ");
        }
        System.out.println();
        pop();
        for(int i =top; i>=0;i--){
            System.out.print(stack[i]+" ");
        }
    }
    static void push(int num){
        if(stack == null){
            stack = new int[2];
        }
        if(top == stack.length-1){
            stack = Arrays.copyOf(stack,stack.length*2);
        }stack[++top] = num;
    }
    static int pop(){
        if(top == -1){
            System.out.println("Underflow Condition");
        }
        return stack[top--];
    }
    static int[] maxelem(int[] arr){
        int[] res = new int[arr.length];
        int[] stack = new int[arr.length];
        int top = -1;
        for(int i = arr.length-1; i>=0; i--){
            while(top!=-1 && stack[top]<= arr[i]){
                top--;
            }
            if(top == -1){
                res[i] = -1;
            }else{
                res[i] = stack[top];
            }stack[top++] = arr[i];
        }return res;
    }
}
class MyStack{
    int[] arr;
    int top;
    int capacity;
    MyStack(int size){
        arr = new int[size];
        this.capacity = size;
        top = -1;
    }
}
