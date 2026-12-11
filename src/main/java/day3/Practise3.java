package day3;

import javax.print.attribute.IntegerSyntax;
import java.util.*;

public class Practise3 {
    public static void main(String[] args){
//        int[] a = {1,2,4};
//        double []b ={1.2, 3.5, 6.8};
//        char[] c = {'a','b','c'};
//        Object [] Final = {a,b,c};
//        System.out.println(Arrays.toString(Final));
//        List<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        list.add(0,5);
//        list.add(1,15);
//        list.set(0,3);
//        Iterator<Integer> it = list.iterator();
//        while(it.hasNext()){
//            System.out.println(it.next());
//        }
//
//        list.remove(Integer.valueOf(3));
//        System.out.println(list.get(0));
//        list.retainAll(Arrays.asList(10,30));
//        System.out.println(list.contains(15));
//        System.out.println(list.isEmpty());
//        List<Integer> list1 = new LinkedList<>();
//        list1.add(4);
//        list1.add(6);
//        list1.add(7);
//        Iterator <Integer> it1 = list1.iterator();
//        System.out.println(list1);
//        List<Integer> vector = new Vector<>();
//        vector.add(5);
//        vector.add(6);
//        vector.add(7);
//        vector.add(8);
//        vector.get(5);
//        vector.set(1,5);
//        vector.remove(6);
//        vector.indexOf(5);
//        System.out.println(vector.lastIndexOf(5));
//        System.out.println(vector.size());
//        System.out.println();
//
//        List<String> obj1 = new ArrayList<>();
//        Stack<String> obj2 = (Stack) new Vector<>();

        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();
        a.add(4);
        a.add(5);
        a.add(8);
        a.add(10);
        b.add(3);
        b.add(9);
        a.addAll(b);
        System.out.println(a);
        System.out.println(b);
    }
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    class Leetcode{
        public int longestOnes(int[] nums, int k) {
            int left =0, right =0, maxlen =0, zero =0;
            while(right < nums.length){
                if(nums[right] ==0){
                    zero++;
                }
                while(zero>k){
                    if(nums[left] == 0) {
                        zero--;
                    }left++;
                }
                if(zero<=k){
                    maxlen = Math.max(maxlen, right - left +1);
                }
                right++;
            }return maxlen;
        }
        public int longestsubstringwithk(String s, int k){
            int left =0, maxlen =0;
            Map<Character,Integer> map = new HashMap<>();
            if(s.isEmpty() || k <=0){
                return 0;
            }
            for(int right =0; right < s.length(); right++){

                map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
                while(map.size()>k){
                    map.put(s.charAt(left), map.get(s.charAt(left))-1);
                    if(map.get(s.charAt(left)) == 0){
                        map.remove(s.charAt(left));
                    }left++;
                }maxlen = Math.max(maxlen, right - left +1);
            }
            return maxlen;
        }


    }
}
