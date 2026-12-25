package DSA_TAKE_INPUT;

import java.util.PriorityQueue;
import java.util.Scanner;

public class kth_Larget_Element_215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        findKthLarget sol = new findKthLarget();
        System.out.println(sol.findKthLarget(nums, k));
    }
}

class findKthLarget {
    public int findKthLarget(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < nums.length; i++) {

            if(pq.size() < k) {
                pq.add(nums[i]);
            } else if (pq.peek() < nums[i]) {
                pq.remove();
                pq.add(nums[i]);
            }
        }
        return pq.peek();
    }
}