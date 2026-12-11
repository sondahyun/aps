package Silver;

import java.util.*;
import java.io.*;

public class S2563 {

	public static StringBuilder sb = new StringBuilder();
	public static int[][] paper;
	public static int T;
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		paper = new int[100][100];
		
		T = Integer.parseInt(st.nextToken());
		
		for (int i = 0; i < T; i++) {
			st = new StringTokenizer(br.readLine());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			
			for (int n = x; n < x+10; n++) {
				for (int m = y; m < y+10; m++) {
					paper[n][m] = 1;
				}
			}
		}
		
		int area = 0;
		
		for (int i = 0; i < 100; i++) {
			for (int j = 0; j < 100; j++) {
				if (paper[i][j] == 1) {
					area++;
				}
			}
		}
		sb.append(area);
		System.out.println(sb);
		
	}

}
