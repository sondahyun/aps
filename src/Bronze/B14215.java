package Bronze;

import java.util.*;
import java.io.*;

public class B14215 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int a = Integer.parseInt(st.nextToken());
		int b = Integer.parseInt(st.nextToken());
		int c = Integer.parseInt(st.nextToken());
		
		int array[] = new int[3];
		array[0] = a;
		array[1] = b;
		array[2] = c;
		int sum = 0;
		
		Arrays.sort(array);
		
		if (array[2] >= array[0] + array[1]) {
			sum += (array[0] + array[1]);
			sum += array[0] + array[1] - 1;
		} else {
			sum += array[0] + array[1] + array[2];
		}
		
		sb.append(sum);
		System.out.println(sb);
	}

}
