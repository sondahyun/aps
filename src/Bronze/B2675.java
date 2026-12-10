package Bronze;

import java.io.*;
import java.util.*;

public class B2675 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(in.readLine());
        int T = Integer.parseInt(st.nextToken());
        for(int i = 0; i < T; i++) {
        	st = new StringTokenizer(in.readLine());
        	int R = Integer.parseInt(st.nextToken());
        	String S = st.nextToken();
        	
        	for (int j = 0; j < S.length(); j++) {
        		for (int m = 0; m < R; m++) {
        			sb.append(S.charAt(j));
        		}
        	}
        	sb.append("\n");
        }
        
        System.out.println(sb);
    }
}
