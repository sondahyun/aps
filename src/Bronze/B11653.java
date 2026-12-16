package Bronze;

import java.util.*;
import java.io.*;

public class B11653 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int[] array = new int[N];
		int j = 0;
		
		for (int i = 2; i <= N; i++) {
			if (N % i == 0) {
				N /= i;
				array[j] = i;
				j++;
				i--;
			}
		}
		for (int i = 0; i < j; i++) {
			sb.append(array[i]).append("\n");
		}
		System.out.println(sb);
	}

}
