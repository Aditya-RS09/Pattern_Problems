import java.util.*;

public class tapping_rainer_water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = { 4, 2, 0, 6, 3, 2, 5 };

        // this is for left max
        int new_leftmaxx[] = new int[arr.length];
        int leftmax = arr[0];
        new_leftmaxx[0] = leftmax;

        for (int i = 1; i < arr.length; i++) {
            if (leftmax < arr[i]) {
                leftmax = arr[i];
            }
            new_leftmaxx[i] = leftmax;
        }
        for (int i = 0; i < new_leftmaxx.length; i++) {
            System.out.print(new_leftmaxx[i] + " ");
        }
        System.out.println();

        // this is for right max
        int new_rightmax[] = new int[arr.length];

        int rightmax = arr[arr.length - 1];
        new_rightmax[new_rightmax.length - 1] = rightmax;
        for (int i = arr.length - 2; i >= 0; i--) {
            if (rightmax < arr[i]) {
                rightmax = arr[i];
            }
            new_rightmax[i] = rightmax;
        }
        for (int i = 0; i < new_leftmaxx.length; i++) {
            System.out.print(new_rightmax[i] + " ");
        }

        // now calcuating the tapped water
        int tapped_water = 0;
        for (int i = 0; i < arr.length; i++) {
            int waterlevel = Math.min(new_leftmaxx[i], new_rightmax[i]);
            tapped_water += waterlevel - arr[i];

        }
        System.out.println(tapped_water);

    }
}
