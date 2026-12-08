package Bronze;

import java.io.*;
import java.util.*;

public class B2743 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        String alpa = st.nextToken();
        
        sb.append(alpa.length());
        System.out.println(sb);
    }
}
