package Bronze;

import java.util.*;
import java.io.*;

public class B24266 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		long n = Long.parseLong(st.nextToken());
		
		sb.append(n * n * n);
		sb.append("\n");
		sb.append("3");
		System.out.println(sb);
		
	}

}
