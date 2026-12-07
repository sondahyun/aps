package Bronze;

import java.io.*;
import java.util.*;

public class B3052 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int[] array = new int[42]; // 나머지 저장 배열 
        StringTokenizer st;
        int count = 0;
        
        for (int i = 0; i < 10; i++) {
        	st = new StringTokenizer(in.readLine());
        	int a = Integer.parseInt(st.nextToken());
        	
        	array[a % 42]++;
        }
        
        for (int i = 0; i <= 41; i++) {
        	if (array[i] > 0) {
        		count++;        	
        	}
        }
        sb.append(count);
        System.out.println(sb);
    }
}
