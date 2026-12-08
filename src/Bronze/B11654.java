package Bronze;

import java.io.*;
import java.util.*;

public class B11654 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        char word = st.nextToken().charAt(0);
        sb.append((int)word);
        System.out.println(sb);
    }
}
