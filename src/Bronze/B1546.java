package Bronze;

import java.io.*;
import java.util.*;

public class B1546 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = 0;
        int max = Integer.MIN_VALUE;
        st = new StringTokenizer(in.readLine());
        double[] array = new double[N];
        for (int i = 0; i < N; i++) {
        	int a = Integer.parseInt(st.nextToken());
        	if (max < a) {
        		max = a;
        	}
        	array[i] = a;
        }
//        sb.append(max).append("\n");
        
        double sum = 0;
        
        for (int i = 0; i < N; i++) {
        	array[i] = (array[i] / max) * 100;
        	sum += array[i];
//        	sb.append(array[i]).append(" ");
        }
        double average = sum / N;
        sb.append(average).append(" ");
        System.out.println(sb);
    }
}
