package Bronze;

import java.io.*;
import java.util.*;

public class B10809 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        char[] s = st.nextToken().toCharArray();
        
        int[] array = new int['Z'-'A' + 1];
        Arrays.fill(array, -1);
        
        for (int i = 0; i < s.length; i++) { // baekjoon
        	for (int j = 0; j < array.length; j++) { // a-z
        		if ((s[i] - 'a') == j && (array[j] == -1)) {
        			array[j] = i;
        			break;
        		}
        	}
        }
        
        for (int i = 0; i < ('Z'-'A' + 1); i++) {
        	sb.append(array[i]).append(" ");
        }
        
        System.out.println(sb);
    }
}
