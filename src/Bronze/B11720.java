package Bronze;

import java.io.*;
import java.util.*;

public class B11720 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int sum = 0;
        
    	st = new StringTokenizer(in.readLine());

    	char[] array = st.nextToken().toCharArray();
        for(int i = 0; i < N; i++) {
        	sum += (array[i] - '0');
        }
        sb.append(sum);
        System.out.println(sb);
        
    }
}
