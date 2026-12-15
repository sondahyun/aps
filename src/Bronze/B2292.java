package Bronze;

import java.util.*;
import java.io.*;
public class B2292 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		
		int temp = 0;
		int i = 1;
		if (N == 1) {
			sb.append(1);
			System.out.println(sb);
			return;
		}
		while (true) {
			if (temp < N - 1) {
				temp += (6 * i);
				i++;
			} else {
				sb.append(i);
				break;
			}
		}
		System.out.println(sb);
	}

}
