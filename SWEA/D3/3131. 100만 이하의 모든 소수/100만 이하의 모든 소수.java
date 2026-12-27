public class Solution {
    public static void main(String[] args) {
        final int MAX = 1_000_000;
        boolean[] isComposite = new boolean[MAX + 1];

        isComposite[0] = true;
        isComposite[1] = true;

        for (int i = 2; i * i <= MAX; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= MAX; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 2; i <= MAX; i++) {
            if (!isComposite[i]) {
                sb.append(i).append(' ');
            }
        }

        System.out.println(sb.toString().trim());
    }
}