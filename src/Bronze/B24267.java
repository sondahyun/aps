package Bronze;

import java.util.*;
import java.io.*;

public class B24267 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		long n = Long.parseLong(st.nextToken());
		
		long count = 0;
	    
//		for (int i = 1; i <= n - 2; i++) {
//			for (int  j = i + 1; j <= n - 1; j++) {
//				for (int k = j + 1; k <= n; k++) {
//					count++;
//				}
//			}
//		}
		
		
		sb.append(count).append("\n");
		sb.append(3);
		
		System.out.println(sb);

	}

}
