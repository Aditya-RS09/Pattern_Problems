public class jum_game_ll {
    public static void main(String[] args) {
        int nums[] = { 2, 3, 1, 1, 4 };
        int maxr = 0;
        int count = 0;
        for (int i = 1; i <= nums[0]; i++) {
            maxr = Math.max(maxr, i + nums[i]);
            count++;
        }

        if (maxr >= nums.length - 1) {
            System.out.println(count);
        }
    }
}
