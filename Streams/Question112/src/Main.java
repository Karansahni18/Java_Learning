import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {

        int[] a = {2, -1, 3, -2, 4};
        int[] b = {-5, -2, -8};
        int[] c = {4, -1, 2};
        int[] d = {1, 2, 3};

        System.out.println(maxSubarraySumAtMostK(a,3));
        System.out.println(maxSubarraySumAtMostK(b,2));
        System.out.println(maxSubarraySumAtMostK(c,1));
        System.out.println(maxSubarraySumAtMostK(d,10));

    }

    public static int maxSubarraySumAtMostK(int[] nums, int k) {

        if (nums == null || nums.length == 0 || k <= 0) {
            throw new IllegalArgumentException();
        }

        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> deque = new ArrayDeque<>();
        long answer = Long.MIN_VALUE;

        for(int i = 1; i <= n; i++) {

            while(!deque.isEmpty() && deque.peekFirst() < i - k) {

                deque.pollFirst();
            }

            int j = i - 1;

            while(!deque.isEmpty() && prefix[deque.peekLast()] >= prefix[j]) {
                deque.pollLast();
            }

           deque.offerLast(j);

            answer = Math.max(answer, prefix[i] - prefix[deque.peekFirst()]);
        }

        return Math.toIntExact(answer);
    }
}
