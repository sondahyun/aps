package Bronze;

import java.io.*;
import java.util.*;

public class B9086 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        int T = Integer.parseInt(st.nextToken());
        String[] s = new String[T];

        for (int i = 0; i < T; i++) {
            st = new StringTokenizer(in.readLine());

        	s[i] = st.nextToken();
            sb.append(s[i].charAt(0)).append(s[i].charAt(s[i].length() - 1)).append("\n");

        }
        System.out.println(sb);
    }
}
