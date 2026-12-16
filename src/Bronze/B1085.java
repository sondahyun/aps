package Bronze;

import java.util.*;
import java.io.*;

public class B1085 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int x = Integer.parseInt(st.nextToken());
		int y = Integer.parseInt(st.nextToken());
		int w = Integer.parseInt(st.nextToken());
		int h = Integer.parseInt(st.nextToken());
		
		int result;
		
		int minY = Math.min(y, h-y);
		int minX = Math.min(x, w-x);
		
		sb.append(Math.min(minX, minY));
		
		System.out.println(sb);
	}

}
