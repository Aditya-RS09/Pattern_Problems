import java.util.*;

public class Leet4 {

    public static void main(String[] args) {
        int nums1[] = { 1, 3, 7 };
        int nums2[] = { 2 };

        int nums3[] = new int[nums1.length + nums2.length];

        System.arraycopy(nums1, 0, nums3, 0, nums1.length);
        System.arraycopy(nums2, 0, nums3, nums1.length, nums2.length);
        Arrays.sort(nums3);

        // for(int i=0;i<result.length;i++){
        // System.out.println(result[i]);
        // }
        int mid = nums3.length / 2;
        double median;

        if (nums3.length % 2 != 0) {
            median = nums3[mid];
        } else {
            median = (nums3[mid - 1] + nums3[mid]) / 2.0;
        }
        System.out.println(median);

    }
}
