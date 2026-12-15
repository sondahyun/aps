package Bronze;

import java.util.*;
import java.io.*;

public class B2903 {
	public static StringBuilder sb = new StringBuilder();
	public static int N;
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		int result = 1;

		for (int i = 0; i < N; i++) {
			result *= 2;
		}
		result = result + 1;
		sb.append(result * result);
		
		System.out.println(sb);
		
	}

}
