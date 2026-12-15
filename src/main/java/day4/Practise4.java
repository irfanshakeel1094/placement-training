package day4;

import java.util.*;
import java.util.stream.Collectors;

public class Practise4 {
    public static void main(String[] args) {

//        String s = new String("Java");
//        StringBuffer s1 = new StringBuffer("Python");
//        StringBuilder s2 = new StringBuilder("C++");
//        System.out.println(s1);
//        String s3 = String.join("-","Java","Programming");
//        System.out.println(s3);
//        String str = "Java,Python,C++";
//        String[] arr = str.split(",");
//        System.out.println(Arrays.toString(arr));
//        String str1 = "Java Python Spring Boot Microservices";
//        String[] arr1 = str1.split(" ");
//        System.out.println(Arrays.toString(arr1));
//        for(String c : arr1){
//            System.out.println(c);
//        }
//        System.out.println(s.repeat(5));
//        char [] car = s.toCharArray();
//        System.out.println(Arrays.toString(car));
//        System.out.println(s.isBlank());
//        String a = "a1b4b5n5m6";
//        System.out.println(a.replaceAll("[0-9]",""));
//        System.out.println(a.replace("a","o"));
//        StringBuffer s1 = new StringBuffer();
//        s1.append("taj");
//        s1.insert(2,"e");
//        System.out.println(s1.capacity());
//        String temp = "Hello";
//        String result = "";
//        for(int i = temp.length()-1;i>0; i--){
//            result += temp.charAt(i);
//        }
//        System.out.println(result);
//        int left =0, right = temp.length();
//        Solution sol = new Solution();
//        sol.currency(564);
//        int[] arr = {1,3,2,2,3,4,6,7};
//        int target = 2;
//        List<Integer> list = Arrays.stream(arr)
//                        .boxed()
//                                .toList();
//        System.out.println(list.indexOf(target));
//        Set<Integer> set = Arrays.stream(arr)
//                .boxed()
//                .collect(Collectors.toCollection(HashSet:: new));
//        System.out.println(set);
//        int n = s.nextInt();

    }
    static class Solution{
        void currency(int money){
            System.out.println("500 --> notes"+money/500);money%=500;
            System.out.println("200 --> notes"+money/200);money%=200;
            System.out.println("100 --> notes"+money/100);money%=100;
            System.out.println("50 --> notes"+money/50);money%=50;
            System.out.println("20 --> notes"+money/20);money%=20;
            System.out.println("10 --> notes"+money/10);money%=10;
            System.out.println("5 --> notes"+money/5);money%=5;
            System.out.println("2 --> notes"+money/2);money%=2;
            System.out.println("1 --> notes"+money/1);money%=1;

        }
        void pattern1(int n){
            for(int i =0; i< n; i++){
                for(int j =0; j< n;j++){
                    System.out.print(i);
                }System.out.println();
            }
        }

    }

    }
