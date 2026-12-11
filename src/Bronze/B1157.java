package Bronze;

import java.io.*;
import java.util.*;

public class B1157 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        char[] s = in.readLine().toUpperCase().toCharArray();
        // System.out.println(s);
        
        char array[] = new char['Z' + 1];

        for (int i = 0; i < s.length; i++)
        {
        	array[s[i]]++;
        }
        char max = 0; // 가장 많이 나온 글자 
        int maxCount = -1; // 가장 많이 나온 글자의 횟수 
        boolean check = false;
        
        for (int i = 'A'; i < 'Z' + 1; i++) { // array[] 순
        	if (array[i] > maxCount) {
        		max = (char)(i);
//        		System.out.println(max);
        		maxCount = array[i];
        		check = false;
        	} else if (array[i] == maxCount && array[i] != 0) {
        		check = true;
        	} else if (array[i] < maxCount) {
        		continue;
        	}
        
        }
        
        if (check == true) {
        	sb.append("?");
        } else {
        	sb.append(max);
        }
        System.out.println(sb);
    }
}
