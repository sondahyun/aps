package Bronze;

import java.util.*;
import java.io.*;

public class B5073 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int a = Integer.parseInt(st.nextToken());
		int b = Integer.parseInt(st.nextToken());
		int c = Integer.parseInt(st.nextToken());
		while (a != 0 || b != 0 || c != 0 ) {
			int array[] = new int[3];
			array[0] = a;
			array[1] = b;
			array[2] = c;
			
			Arrays.sort(array);
			
			if (c >= a + b) {
				sb.append("Invalid").append("\n");
			} else {
				if (a == b && b == c) {
					sb.append("Equilateral").append("\n");
				} else if (a == b || b == c || c == a) {
					sb.append("Isosceles").append("\n");
				} else {
					sb.append("Scalene").append("\n");
				}
			}
			
			st = new StringTokenizer(br.readLine());
			
			a = Integer.parseInt(st.nextToken());
			b = Integer.parseInt(st.nextToken());
			c = Integer.parseInt(st.nextToken());
		}
		
		System.out.println(sb);

	}
	
	

}
