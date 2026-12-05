import java.util.*;
import java.io.*;

class Solution{
    public static void main(String args[]) throws Exception{
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int T;
        T=sc.nextInt();

        for(int tc = 1; tc <= T; tc++) {
            int N = sc.nextInt();
            int N2 = sc.nextInt();

            int[] arr = new int[N];

            for(int i=0; i<N2; i++) {
                int Index = sc.nextInt();
                arr[Index-1] = 1;
            }

            sb.append("#" + tc);
            for(int i=0; i<N; i++) {
                if(arr[i]==0) {
                    sb.append(" " + (i+1));
                }
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}