package Bronze;

import java.util.*;
import java.io.*;

public class B2501 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[] array = new int[N];
		
		int j = 0;
		
		for (int i = 1; i <= N; i++) {
			if (N % i == 0) {
				array[j] = i;
				j++;
			}
		}
		
		sb.append(array[K-1]);
		System.out.println(sb);
		
	}

}
