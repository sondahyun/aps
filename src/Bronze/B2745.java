package Bronze;

import java.util.*;
import java.io.*;

public class B2745 {

	public static StringBuilder sb = new StringBuilder();
	public static int N;
	public static int B;
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		String N = st.nextToken();
		char[] Nchar = N.toCharArray();
		int B = Integer.parseInt(st.nextToken());
		int sum = 0;
		
		for (int i = Nchar.length - 1; i >= 0; i--) {
			int a = 0;
			if (Nchar[i] > '9') {
				a = Nchar[i] - 'A' + 10;
			} else if (Nchar[i] <= '9') {
				a = Nchar[i] - '0';
			}
			sum += a * Math.pow(B, Nchar.length - i - 1);
		}
		
		sb.append(sum);
		System.out.println(sb);
	}

}
