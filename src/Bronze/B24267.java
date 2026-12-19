package Bronze;

import java.util.*;
import java.io.*;

public class B24267 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		long n = Long.parseLong(st.nextToken());
		
		long count = n * (n - 1) * (n - 2) / 6;
		
		sb.append(count).append("\n");
		sb.append(3);
		
		System.out.println(sb);

	}

}
