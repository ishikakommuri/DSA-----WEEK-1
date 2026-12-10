import java.util.Scanner;

public class MaxSub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int currentSum = 0;
        int maxSum = nums[0];

        for (int i = 0; i < n; i++) {
            currentSum = currentSum + nums[i];

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }

            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        System.out.println(maxSum);

        sc.close();
    }
}