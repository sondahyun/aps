package Bronze;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class B10813 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =  new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[] array = new int[n + 1];
        
        for (int i = 0; i < n; i++) {
        	array[i + 1] = i + 1;
        }
        
        for (int i = 0; i < m; i++) {
        	st = new StringTokenizer(br.readLine());
        	int a = Integer.parseInt(st.nextToken());
        	int b = Integer.parseInt(st.nextToken());
        	
        	int temp = array[a];
        	array[a] = array[b];
        	array[b] = temp;
        }
        for (int i = 0; i < n; i++) {
        	sb.append(array[i+1] + " ");
        }
//        sb.append(array.toString());
        System.out.println(sb);
    }
}
