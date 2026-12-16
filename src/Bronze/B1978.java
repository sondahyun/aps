package Bronze;

import java.util.*;
import java.io.*;

public class B1978 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int T = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		int count = 0;
		
		for (int i = 0; i < T; i++) {
			int n = Integer.parseInt(st.nextToken());

			for (int j = 2; j <= n; j++) {
				if (n % 2 == 0) {
					break;
				}
				if (n == j) {
					count++;
				}
			}
		}
		sb.append(count);
		System.out.println(sb);
	}

}
