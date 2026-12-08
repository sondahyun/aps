package Bronze;

import java.io.*;
import java.util.*;

public class B27866 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        String array = st.nextToken();
        st = new StringTokenizer(br.readLine());
        
        int index = Integer.parseInt(st.nextToken()) - 1;
        
        System.out.println(array.charAt(index));
    }
}
