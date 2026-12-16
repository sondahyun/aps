package Bronze;

import java.util.*;
import java.io.*;

public class B2581 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int M = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		
		int array[] = new int[N - M + 1];
		int index = 0;
		int sum = 0;
		int flag = 0; // 소수아님 
		
		for (int i = M; i <= N; i++) {
			if (i == 2) {
				array[index] = i;
				flag = 1; // 소수임 
				index++;
				sum += i;
			}
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					break;
				}
				if (i - 1 == j) {
					array[index] = i;
					flag = 1; // 소수임 
					index++;
					sum += i;
				}
			}
		}
		if (flag == 0) {
			sb.append("-1");
		}
		else {
			sb.append(sum).append("\n");
			sb.append(array[0]);
		}
		

		System.out.println(sb);
	}

}
