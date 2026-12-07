package Bronze;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class B10818 {
	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		int n = Integer.parseInt(in.readLine());
		StringTokenizer st = new StringTokenizer(in.readLine());
		
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		
		for (int i = 0; i < n; i++) {
			int a = Integer.parseInt(st.nextToken());
			min = Math.min(a, min);
			max = Math.max(a, max);
		}
		
		sb.append(min + " ").append(max);
		System.out.println(sb);
	}
   
}

/*
int min = Integer.parseInt(st.nextToken());
int max = min;

for (int i = 0; i < n-1; i++) {
	int temp = Integer.parseInt(st.nextToken());
	if (min > temp) {
		min = temp;
	} 
	if (max < temp) {
		max = temp;
	}
}*/