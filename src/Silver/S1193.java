package Silver;

import java.util.*;
import java.io.*;

public class S1193 {
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int X = Integer.parseInt(st.nextToken());
		int[][] array = new int[1000][1000];
		int x = 1;
		int y = 1;
		int z = 1; // 1일 경우 오른쪽으로 이동, 0일 경우 왼쪽으로 이동 
		for (int i = 1; i < X; i++) {
			if (x == 1 && z == 1) {
				y++;
				z = 0;
			}
			else if (x == 1 && z == 0) {
				x++;
				y--;
			}
			else if (y == 1 && z == 0) {
				x++;
				z = 1;
			} 
			else if (y == 1 && z == 1) {
				x--;
				y++;
			} 
			else if (z == 0) {
				x++;
				y--;
			} 
			else if (z == 1) {
				x--;
				y++;
			}
		}
		sb.append(x).append("/").append(y);
		System.out.println(sb);

	}

}
