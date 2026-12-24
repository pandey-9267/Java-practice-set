package DSA_TAKE_INPUT;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

public class Plus_One_66 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        plusone sol = new plusone();
        System.out.println(Arrays.toString(sol.plusOne(nums)));

    }
}

class plusone {
    public int[] plusOne (int[] nums) {
        for (int i = nums.length-1 ; i >= 0; i--) {
            if (nums[i] < 9) {
                nums[i]++ ;
                return nums;
            }

            nums[i] = 0;
        }

        int[] ans = new int[nums.length+1];
        ans[0] = 1;
        return ans;
    }
}
