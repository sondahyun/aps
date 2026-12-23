package Silver;

import java.io.*;
import java.util.*;

public class S24313 {
	public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a1 = Integer.parseInt(st.nextToken());
        int a0 = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());
        
        int c = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());

        int n0 = Integer.parseInt(st.nextToken());
        
        if (a1 * n0 + a0 > c * n0) {
        	sb.append(0);
        	System.out.println(sb);
        	return;
        }
        if (a1 > c) {
        	sb.append(0);
        	System.out.println(sb);
        	return;
        }
        sb.append(1);
        System.out.println(sb);
        
    }
}