package Bronze;

import java.util.*;
import java.io.*;

public class B24265 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		long N = Long.parseLong(st.nextToken());
		long rst = N * (N-1) / 2;
		sb.append(rst).append("\n");
		sb.append("2");
		System.out.println(sb);

	}

}
