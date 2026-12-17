package Bronze;

import java.io.*;
import java.util.*;

public class B3009 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int A[] = new int[1001];
		int B[] = new int[1001];
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		
		for (int i = 0; i < 3; i++) {
			st = new StringTokenizer(br.readLine());
			
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			
			
			A[x] += 1;
			B[y] += 1;
			
			if (max < x) {
				max = x;
			}
			if (min > x) {
				min = x;
			}
			if (max < y) {
				max = y;
			}
			if (min > y) {
				min = y;
			}
		}
		
		for (int i = min; i <= max; i++) {
			if (A[i] == 1) {
				sb.append(i).append(" ");
			}
		}
		for (int i = min; i <= max; i++) {
			if (B[i] == 1) {
				sb.append(i).append(" ");
			}
		}
		System.out.println(sb);

	}

}
