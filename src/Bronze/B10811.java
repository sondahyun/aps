package Bronze;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class B10811 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] basket = new int[N + 1];
        
        for (int i = 0; i < N + 1; i++) {
        	basket[i] = i;
        }
        for (int i = 0; i < M; i++) {
        	st = new StringTokenizer(in.readLine());
        	int a = Integer.parseInt(st.nextToken());
        	int b = Integer.parseInt(st.nextToken());
        	
        	while (a <= b) {
        		int temp = basket[a];
        		basket[a] = basket[b];
        		basket[b] = temp;
        		a++;
        		b--;
        	}
        }
        for (int i = 1; i < N + 1; i++) {
        	sb.append(basket[i]).append(" ");
        }
        System.out.println(sb);
    }
}
