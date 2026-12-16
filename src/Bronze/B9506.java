package Bronze;

import java.util.*;
import java.io.*;

public class B9506 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		
		while (N != -1) {
			int array[] = new int[N];
			int j = 0;
			int count = 0;
			for (int i = 1; i < N; i++) {
				if (N % i == 0) {
					array[j] = i;
					count += i;
					j++;
				}
			}
			if (count == N) {
				sb.append(N).append(" = ");
				for (int i = 0; i <= j; i++) {
					if (i == j - 1) {
						sb.append(array[i]).append("\n");
					} else if (i != j) {
						sb.append(array[i]).append(" + ");
					}
				}
			} else {
				sb.append(N).append(" is NOT perfect.\n");
			}
			st = new StringTokenizer(br.readLine());
			
			N = Integer.parseInt(st.nextToken());
		}
		System.out.println(sb);

		
		
	}

}
