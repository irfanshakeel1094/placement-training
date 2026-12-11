package day2;

import java.util.Arrays;

import static java.util.Arrays.sort;


public class Practise2 {
    public static void main(String[] ars){
        Leetcode code = new Leetcode();
//        int [] arr = { 1,3,5,6,2,7};
//        sort(arr);
//        System.out.println(Arrays.toString(arr));
//        int [] arr1 = {1,4,9,3,8};
//        Arrays.sort(arr1,1,3);
//        System.out.println(Arrays.toString(arr1));
//        int index = Arrays.binarySearch(arr,5);
//        System.out.println(index);
//        System.out.println(Arrays.equals(arr, arr1));
//        System.out.println(Arrays.mismatch(arr, arr1));
//        System.out.println(Arrays.compare(arr, arr1));
//        int[] arr3 = new int[5];
//        Arrays.fill(arr3,10);
//        System.out.println(Arrays.toString(arr3));
//        int[] arr4 = Arrays.copyOf(arr1,5);
//        System.out.println(Arrays.toString(arr4));
//        int[] arr5 = Arrays.copyOfRange(arr4,2,5);
//        System.out.println(Arrays.toString(arr5));
//        int[] arr6 = new int[6];
//        Arrays.setAll(arr6, i->(i+1)*2);
//        System.out.println(Arrays.toString(arr6));
//        int[] a = {10,20,30};
//        int[] b = Arrays.copyOf(a,5);
//        System.out.println(Arrays.toString(b));
//        int [] arrx = {10,20,30,4,5,9};
//        int [] arry = new int [7];
//        System.arraycopy(arrx, 0,arry,0,3);
//        System.out.println(Arrays.toString(arry));
//        System.out.println(Arrays.compare(arrx, arry));
//        int[][] arr = {
//                {10, 20, 30},
//                {40, 50, 60}
//        };
//        int[][] arr2 ={
//                {10, 20, 30},
//                {40, 30, 60}
//        };
//        System.out.println(Arrays.deepToString(arr));
//        System.out.println(Arrays.deepEquals(arr, arr2));
//        int [] arr3 = {10,20,4,50,6};
//        int sum = Arrays.stream(arr3).sum();
//        System.out.println(sum);
//        double min = Arrays.stream(arr3).average().orElse(0);
//        System.out.println(min);
//        int[] even = Arrays.stream(arr3)
//                .filter(x-> x%2==0)
//                .toArray();
//        System.out.println(Arrays.toString(even));
//        int[] odd = Arrays.stream(arr3)
//                .filter(x->x%2!=0)
//                .toArray();
//        long even1 = Arrays.stream(arr3)
//                .filter(x-> x%2==0)
//                .count();
//        long odd1 = Arrays.stream(arr3).filter(x-> x%2!=0)
//                        .count();
//        System.out.println(odd1);
//        System.out.println(even1);
//        System.out.println(code.countk(arr3, 4));
        int[] a = {1,2,4};
        double []b ={1.2, 3.5, 6.8};
        char[] c = {'a','b','c'};
        Object [] Final = {a,b,c};
        System.out.println(Arrays.toString(Final));

    }

}
class Leetcode{
    int countk(int[] arr,int n){
//        int count =0;
//        for(int num : arr){
//            if(num == n) count++;
//        }return count;
        int count = (int)Arrays.stream(arr).filter(i->i==n).count();
        return count;
    }
    int sumofsliding(int[] arr, int k){
        int sum =0;
        for(int i =0; i< k; i++){
            sum += arr[i];
        }
        int maxsum = sum;
        for(int i =k; i< arr.length;i++){
            sum += arr[i];
            sum -= arr[i-k];
            maxsum = Math.max(maxsum, sum);
        }return maxsum;
    }
    int minsize(int[] arr, int k){
        int n = arr.length;
        int min_arr = Integer.MAX_VALUE;
        int sum =0;
        int left =0;
        for(int right = 0; right<n; right++){
            sum += arr[right];
            while(sum >= k){
                min_arr = Math.min(min_arr,right-left+1);
                sum -= arr[left];
                left++;
            }
        }return min_arr;
    }
    int[] reversearray(int[] arr){
        int left =0; int right = arr.length-1;
        while(left<right){
            left = left ^ right;
            right = left ^ right;
            left = left ^ right;
            left++;right--;
        }return arr;
    }
}
