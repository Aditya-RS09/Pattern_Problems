import java.util.*;

public class SlidingWindowMax {
    public static void main(String[] args) {
        int nums[] = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;

        int result[] = new int[nums.length];

        int max = 0;
        for (int i = 1; i < k; i++) {
            max = Math.max(nums[max], nums[i]);
            result[i] = max;

        }

        max = 0;
        for (int i = k; i < nums.length; i++) {

        }

    }
}
