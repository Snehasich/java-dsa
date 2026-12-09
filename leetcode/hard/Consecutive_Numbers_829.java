package hard;

public class Consecutive_Numbers_829 {
    public static void main(String[] args) {
        int n = 9;

        System.out.println(consecutiveNumbersSum(n));
    }


    static int consecutiveNumbersSum(int n) {
        int count = 0;

        for (int k = 1; k * (k - 1) / 2 < n; k++) {
            int remaining = n - (k * (k - 1) / 2);

            if (remaining % k == 0) {
                count++;
            }
        }

        return count;
    }

}
