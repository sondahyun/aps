package Bronze;

import java.io.*;
import java.util.*;

public class B2798 {
	public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int card[] = new int[N + 1];
        int sum = 0;
        int max = 0;
        
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
        	int number = Integer.parseInt(st.nextToken());
        	card[i] = number;
        }
        
        for (int i = 1; i <= N - 2; i++) {
        	for (int j = i + 1; j <= N - 1; j++) {
        		for (int k = j + 1; k <= N; k++) {
        			sum = 0;
        			sum += (card[i] + card[j] + card[k]);
        			if (sum <= M) {
        				if (max <= sum) {
        					max = sum;
        				}
        			}
        		}
        	}
        }
        sb.append(max);
        System.out.println(max);
    }
}