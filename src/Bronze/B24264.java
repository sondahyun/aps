package Bronze;

import java.util.*;
import java.io.*;

public class B24264 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		long N = Long.parseLong(st.nextToken());
		
		sb.append(N*N);
		sb.append("\n");
		sb.append(2); // N^2

		System.out.println(sb);
	}

}
