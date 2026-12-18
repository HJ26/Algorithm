import java.io.*;
import java.util.*;

public class Solution{
    public static void main(String[] args) throws Exception{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        for(int tc = 1; tc <= T; tc++) {
            String num = br.readLine();
            System.out.println("#" + tc + " " + ( (num.charAt(num.length()-1) - '0' ) % 2 == 0 ? "Even" : "Odd"));
        }
    }
}
            