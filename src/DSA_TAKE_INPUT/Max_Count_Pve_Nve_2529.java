package DSA_TAKE_INPUT;

import java.util.Scanner;

public class Max_Count_Pve_Nve_2529 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        result sol = new result();
        System.out.println(sol.maximumCount(nums));

        sc.close();
    }
}

class result {
    public int maximumCount(int[] nums) {
        int pCount = 0;
        int nCount = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                nCount++;
            } else if (nums[i] > 0) {
                pCount++;
            }
        }
        int maxIntegerCount = Math.max(nCount, pCount);

        return maxIntegerCount;
    }
}
