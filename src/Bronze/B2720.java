package Bronze;

import java.util.*;
import java.io.*;

public class B2720 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int T = Integer.parseInt(st.nextToken());
		int[] array = {25, 10, 5, 1};
		
		for (int i = 0; i < T; i++) {
			st = new StringTokenizer(br.readLine());
			int money = Integer.parseInt(st.nextToken());
			for (int j = 0; j < array.length; j++) {
				sb.append(money / array[j]).append(" ");
				money = money % array[j];
			}
			sb.append("\n");
		}
		System.out.println(sb);
	}

}
