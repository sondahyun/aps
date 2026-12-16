package Bronze;

import java.io.*;
import java.util.*;

public class B27323 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        int A = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(in.readLine());
        int B = Integer.parseInt(st.nextToken());
        
        sb.append(A*B);
        System.out.println(sb);
    }
}
