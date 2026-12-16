package Bronze;

import java.util.*;
import java.io.*;

public class B2869 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int A = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());
		int V = Integer.parseInt(st.nextToken());
		int count = 0;
		
		if ((V-A) % (A-B) != 0) {
			count++;
			count += (V-A)/(A-B);
		} else {
			count += (V-A)/(A-B);
		}
		
		sb.append(count + 1);
		System.out.println(sb);

	}

}

//int height = 0;
//int day = 1; // 낮 
//int count = 1;
//
//while (height < V) {
//	if (day == 1) {
//		height += A;
//		day = 0;
//	} else if (day == 0) {
//		height -= B;
//		day = 1;
//		count++;
//	}
//}
//sb.append(count);
//System.out.println(sb);
