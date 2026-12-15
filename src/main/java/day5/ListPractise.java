package day5;

import java.util.ArrayList;
import java.util.Arrays;

public class ListPractise {
    public static void main(String[] args) {
//        int [] arr1 = {1, 2, 3, 6};
        Functions fun = new Functions();
//        int[] arr2 = {3, 4, 5, 7};
////        fun.reverseList(arr);
//        List head1 = fun.build(arr1);
//        List head2 = fun.build(arr2);
////        fun.sortUsingArr(head);
//        List result = fun.mergeTwoSortList(head1,head2);
//        while(result!=null){
//            System.out.println(result.data);
//            result = result.next;
//        }
//        System.out.println("null");
//        fun.sumOfList(list);
        int[] arr = {3,2,4,5,6};
        List list = fun.build(arr);
//        fun.sumOfEvenAndOdd(list);
//        fun.maxOfLL(list);
        fun.midOfLL(list);
        

    }
    static class List{
        int data;
        List next;
        List(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class Functions{
        List build(int[] arr){
            if(arr.length == 0){
                return null;
            }
            List head = new List(arr[0]);
            List temp = head;
            for(int i =1; i< arr.length; i++){
                List newNode = new List(arr[i]);
                temp.next = newNode;
                temp = newNode;
            }return head;
        }
        void reverseList(int[] arr){
            List head = new List(arr[0]);
            List temp = head;
            for(int i =1; i< arr.length; i++){
                List newNode = new List(arr[i]);
                temp.next = newNode;
                temp = newNode;
            }temp = head;
            List prev = null;
            List front = null;
            while(temp != null) {
                front = temp.next;
                temp.next = prev;
                prev = temp;
                temp = front;
            }head = prev;
            temp = head;
            while(temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
        void sortUsingArr(List head){
            List temp = head;
            ArrayList<Integer> list = new ArrayList<>();
            while(temp != null){
                list.add(temp.data);
                temp = temp.next;
            }temp = head;
            int size = list.size();
            int arr[] = new int[size];
            for(int i =0; i< size; i++){
                arr[i] = list.get(i);
            }
            Arrays.sort(arr);
            int i =0;
            while(temp!=null){
                temp.data = arr[i];
                System.out.println(temp.data);
                i++;temp = temp.next;
            }
        }
        List mergeTwoSortList(List head1, List head2){
            List temp = new List(-1);
            List head = temp;
            List temp1 = head1;
            List temp2 = head2;
            while(temp1!=null && temp2!=null){
                if(temp1.data < temp2.data){
                    temp.next = temp1;
                    temp = temp.next;
                    temp1 = temp1.next;
                }
                else{
                    temp.next = temp2;
                    temp = temp.next;
                    temp2 = temp2.next;
                }

            }
            if(temp1!=null){
                temp.next = temp1;
            }else if(temp2!=null){
                temp.next = temp2;
            }
            return head.next;
        }
        void mergeSort(int []arr, int low, int high){
            if(low >= high){
                return ;
            }
            int mid = low +(high - low)/2;
            mergeSort(arr,low, mid);
            mergeSort(arr,mid+1, high);
            merge(arr,low, mid, high);
        }
        void merge(int[] arr, int low, int mid, int high){
            int left = low, right = mid+1;
            int[] temp = new int[arr.length];
            int i =0;
            while (left <= mid && right <= high) {
                if (arr[left] <= arr[right]) {
                    temp[i++] = arr[left++];
                } else {
                    temp[i++] = arr[right++];
                }
            } while (left <= mid) {
                temp[i++] = arr[left++];
            }

            while (right <= high) {
                temp[i++] = arr[right++];
            }

            System.arraycopy(temp, 0, arr, low, temp.length);
        }
        void sumOfList(List head){
            List temp = head;
            int sum =0;
            while(temp != null){
                sum += temp.data;
                temp = temp.next;
            }
            System.out.println(sum);
        }
        void sumOfEvenAndOdd(List head){
            List temp = head;
            int evensum =0, oddsum =0;
            evensum += temp.data;
            temp = temp.next;
            int i =1;
            while(temp!=null){
                if(i%2 ==0){
                    evensum += temp.data;
                }else{
                    oddsum += temp.data;
                }
                temp = temp.next;
                i++;
            }
            System.out.println(evensum +" "+oddsum);
        }
        void maxOfLL(List head){
            List temp = head;
            int maxval = Integer.MIN_VALUE;
            while(temp != null){
                maxval = Math.max(maxval,temp.data);
                temp = temp.next;
            }
            System.out.println(maxval);
        }
        void minOfLL(List head){
            List temp = head;
            int minval = Integer.MAX_VALUE;
            while(temp!=null){
                minval = Math.min(minval,temp.data);
                temp = temp.next;
            }
            System.out.println(minval);
        }
        void midOfLL(List head){
            List slow = head;
            List fast = head;
            while(fast != null && fast.next!=null){
                slow = slow.next;
                fast = fast.next.next;
            }
            System.out.println(slow.data);
        }
    }
}

