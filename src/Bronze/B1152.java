package Bronze;

import java.io.*;
import java.util.*;

public class B1152 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int a = 0;
        
        while(st.hasMoreTokens() ) {
        	st.nextToken();
        	a++;
        }
        
        sb.append(a);
        
//        String[] SArray = S.split(" ");
//        sb.append(SArray.length);
        
        System.out.println(a);
       
    }
}
