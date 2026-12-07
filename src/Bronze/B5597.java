package Bronze;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.concurrent.ArrayBlockingQueue;

public class B5597 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int[] array = new int[31];
        
        for (int i = 0; i < 28; i++) {
        	 st = new StringTokenizer(br.readLine());
        	 array[Integer.parseInt(st.nextToken())] = 1;
        }
        for (int i = 1; i <= 30; i++) {
        	if (array[i] == 0) {
        		sb.append(i).append("\n");
        	}
        }
        
        System.out.println(sb);
    }
}
