package day8;

import java.util.Scanner;

public class Recursion {
    static int factorial(int n){
        if(n==1 || n==0) return 1;
        else return n* (factorial(n-1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number for which factial is to be found:");
//        int n = sc.nextInt();
//        System.out.println(factorial(n));
        int[] arr = { 2,4,3,1};
//        print(arr,3);
        System.out.println(linearsearch(0,arr,3));
    }
    static void evenno(int count, int n){
        if(n%2 == 0){
            System.out.println(count);
        }
        evenno(count + 1, n);
    }
    static void evennos(int n){
        if(n<2) return;
        evennos(n-1);
        if(n%2 == 0) System.out.println(n);
    }
    static void oddno(int count, int n){
        if(n%2 != 0) System.out.println(count);
        oddno(count+1, n);
    }
    static void oddnos(int n){
        if(n<2) return;
        oddnos(n-1);
        if(n%2!=0) System.out.println(n);
    }static int count =0;
    static void multip(int n, int count){
        if(n >10) return;
        System.out.println(count*n);
        multip(n,count+1);
    }
    static void multipnos(int n){
        if(n ==0) return;
        System.out.println(5+" * "+n+" = "+n*5);
        multipnos(n-1);
    }
    static void reverseno(int n){
        if(n == 0) return;
        System.out.println(n%10);
        reverseno(n/10);
    }
    static int reverse(int n){
        if(n ==0) return 0;
        return (n%10) * (int) Math.pow(10,(int) Math.log10(n)) + reverse(n/10);
    }
    static boolean palindrome(int n){
        if(n < 0) return false;
        return n == reverse(n);
    }
    static boolean checkPrime(int n, int i){
        if(i > n / i ) return true;
        if(n % i == 0) return false;
        return checkPrime(n, i+1);
    }
    static boolean isBoolean(int n){
        if(n<=1) return false;
        return (checkPrime(n,2));
    }
    static void print(int [] arr, int a){
        if( a < 0) return;
        System.out.println(arr[a]);
        print(arr, a-1);
    }static int cout (int[] a, int target, int i){
        if( i == a.length) return 0;
        int found = 0;
        if(a[i] == target) found =1;
        return found + cout(a,target, i+1);
    }
    static int linearsearch(int i, int [] arr, int target){
        if(i== arr.length) return 0;
        if(arr[i] == target) return i;
        return linearsearch(i+1, arr, target);
    }

}
