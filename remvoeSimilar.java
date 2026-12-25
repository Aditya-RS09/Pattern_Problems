public class remvoeSimilar {
    public static void main(String[] args) {
        int nums[] = { 1, 1, 2 };

        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            int count = 1;
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] != nums[j]) {
                    nums[k] = nums[i];
                    count++;
                }
            }
            System.out.print(count + " ");
            break;
        }
        System.out.println(k);

    }`
}
