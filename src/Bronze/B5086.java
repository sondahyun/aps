package Bronze;

import java.util.*;
import java.io.*;

public class B5086 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int A = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());
		
		while (A != 0 || B != 0) {
			if (A > B ) {
				if (A % B == 0) {
					sb.append("multiple").append("\n");
				} else {
					sb.append("neither").append("\n");
				}
			} else if (A < B) {
				if (B % A == 0) {
					sb.append("factor").append("\n");
				} else {
					sb.append("neither").append("\n");
				}
			}
			
			st = new StringTokenizer(br.readLine());
			A = Integer.parseInt(st.nextToken());
			B = Integer.parseInt(st.nextToken());
		}
		System.out.println(sb);
	}

}
