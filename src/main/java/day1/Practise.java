package day1;

import java.util.Arrays;
import java.util.Scanner;

public class Practise {
    public static void main(String... raj){
        Scanner s = new Scanner(System.in);
//        System.out.println("Hello");
//        System.out.println(20+10+" Value is "+20+10);
//        System.out.println(20+10+" Value is "+(20+10));
        int[] arr = {1,3,4,2,5,6};
//        int[] marks = new int[5];
//        for(int num : arr){
//            System.out.print(num +" ");
//        }
//        System.out.println();
//        for(int i = arr.length-1;i>=0; i--){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println();
//        System.out.println(Arrays.toString(arr));
        Objects obj = new Objects();
//        obj.average(arr);
        obj.product(arr);
//        System.out.println(obj);
//        for(int num : arr){
//            System.out.print(num + " ");
//        }
//        System.out.println("Enter your array size :");
//        int n = s.nextInt();
//        int [] temp = new int[n];
//        for(int i =0; i< n; i++){
//            System.out.println("Enter "+ i +"th element :");
//            temp[i] = s.nextInt();
//            s.nextLine();
//        }
//        for(int num : temp){
//            System.out.println(num);
//        }
//        int [][] nested = {{1,2,3,4},{3,5,2,5},{3,5,2,9}};
//        obj.multidimarr(nested);
//        int [] arr1 = {1,2,4,3,5};
//        int [] arr2 = arr1;
//        arr1[0] = 10;
//        System.out.println(Arrays.toString(arr1));
//        System.out.println(Arrays.toString(arr2));
//        int [][] arr3 = {{1,2,3,4},{3,5,2,5}};
//        int [][] arr4 = arr3.clone();
//        arr4[0][0] = 10;
//        System.out.println(Arrays.deepToString(arr4));
//        System.out.println(Arrays.toString(arr3));
//        obj.sumofArray(arr);
//        obj.maxElem(arr);
//        obj.minElem(arr);
//        obj.evenAndOdd(arr);
//        obj.square(arr);
    }
}
class Objects{
    @Override
    public String toString(){
        return "This is my object";
    }
    void sumofArray(int[] arr){
        int sum =0;
        for(int num : arr){
            sum += num;
        }System.out.println("Sum of Array Element is : "+ sum);
    }
    void maxElem(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int num : arr){
            max = Math.max(max, num);
        }System.out.println(max);
    }
    void minElem(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int num : arr){
            min = Math.min(min,num);
        }System.out.println(min);
    }
    void evenAndOdd(int[] arr){
        int even =0, odd =0;
        for(int num : arr){
            if(num % 2 ==0){
                even += num;
            }else odd += num;
        }System.out.println(odd+" "+even);
    }
    void square(int[] arr){
        for(int num : arr){
            System.out.print(num * num +" ");
        }
    }
    void multidimarr(int [][] arr){
        int n = arr[0].length;
        int m = arr.length;
        System.out.println(n +" "+ m);
    }
    void average(int [] arr){
        int sum =0;
        for(int num : arr){
            sum += num;
        }
        double avg = sum / 2;
        System.out.println(avg);
    }
    void findpos(int[] arr){
        int pos =0;
        int zeros =0;
        int neg =0;
        for(int num : arr){
            if(num > 0) pos++;
            else if(num <0) zeros++;
            else neg++;
        }
        System.out.println(zeros+" "+pos+" "+neg);
    }
    void product (int[] arr){
        int prod =1;
        for(int num : arr){
            prod*=num;
        }
        System.out.println(prod);
    }

}