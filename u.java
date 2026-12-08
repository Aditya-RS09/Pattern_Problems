public class u {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i += 2) {
            for (int j = 1; j <= i; j += 2) {
                System.out.print("*");
            }
            for (int j = i; j <= 8; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j += 2) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 2; i <= 8; i += 2) {
            for (int j = i; j <= 8; j += 2) {
                System.out.print("*");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = i; j <= 8; j += 2) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
