package Bronze;

import java.io.*;
import java.util.*;

public class B10798 {
	public static char[][] array;
	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		array = new char[5][15];
		int maxCount = 0;
		
		for (int i = 0; i < 5; i++) {
			String s = br.readLine();
			for (int j = 0; j < s.length(); j++) {
				array[i][j] = s.charAt(j);
				
				if (maxCount < s.length()) {
					maxCount = s.length();
				}
			}
		}
		
		for (int i = 0; i < maxCount; i++) {
			for (int j = 0; j < 5; j++) {
				if (array[j][i] == 0) {
					continue;
				}
				sb.append(array[j][i]);
			}
		}
		System.out.println(sb);
	}
}
