package Bronze;

import java.io.*;
import java.util.*;

public class B10988 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        String word = st.nextToken();
        
        if (word.length() == 1) {
        	sb.append(1);
            System.out.println(sb);

        	return;
        }
        for (int i = 0; i < word.length()/2; i++) {
        	if (word.charAt(i) == word.charAt(word.length()- i - 1)) {
        		continue;
        	} else {
        		sb.append(0);
                System.out.println(sb);

        		return;
        	}
        }
        sb.append(1);
        System.out.println(sb);
    }
}
