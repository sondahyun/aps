package Bronze;

import java.io.*;
import java.util.*;

public class B2566 {

	public static int[][] array;
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		array = new int[9][9];
		int max = Integer.MIN_VALUE;
		int max_x = 0;
		int max_y = 0;
		
		for (int i = 0; i < 9; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < 9; j++) {
				array[i][j] = Integer.parseInt(st.nextToken());
				if (max < array[i][j]) {
					max = array[i][j];
					max_x = i + 1;
					max_y = j + 1;
				}
			}
		}
		sb.append(max);
		sb.append("\n").append(max_x).append(" ").append(max_y);
		
		System.out.println(sb);
	}

}
