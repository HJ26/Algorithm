import java.util.*;
 
public class Solution {
    static int N, M;
    static long[] arr;
    static long maxTime;
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        int T = input.nextInt();
 
        for (int tc = 1; tc <= T; tc++) {
            N = input.nextInt();
            M = input.nextInt();
 
            arr = new long[N];
            maxTime = 0;
            for (int i = 0; i < N; i++) {
                arr[i] = input.nextInt();
                if (arr[i] > maxTime) {
                    maxTime = arr[i];
                }
            }
 
            System.out.println("#" + tc + " " + binarySearch(0, maxTime * M));
        }
    }
 
    private static long binarySearch(long start, long end) {
 
        long min = maxTime * M;
 
        while (start <= end) {
            long target = 0;
 
            long mid = (start + end) / 2;
            for (int i = 0; i < arr.length; i++) {
                target += mid / arr[i];
            }
 
            if (target < M) {
                start = mid + 1;
            } else {
                if (min > mid) {
                    min = mid;
                }
                end = mid - 1;
            }
        }
        return min;
    }
 
}
