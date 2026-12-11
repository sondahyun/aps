package Silver;

import java.io.*;
import java.util.*;

public class S1316 {
	public static StringBuilder sb = new StringBuilder();
	public static int T;
	public static int count;
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        T = Integer.parseInt(st.nextToken());
        count = 0;
        
        for (int i = 0; i < T; i++) {
        	int[] alpha = new int['z' - 'a' + 1];
        	boolean check = true;
        	
        	char[] word = in.readLine().toCharArray();
        	for (int j = 0 ; j < word.length; j++) {
        		if (alpha[word[j]-'a'] == 0) { // 처음 나온 경우 
        			alpha[word[j]-'a'] = 1;
        			continue;
        		} // 기존에 나왔었지만, 앞 문자랑 동일한 경우 
        		else if (alpha[word[j]-'a'] == 1 &&	(word[j] == word[j-1])) {
        			continue;
        		} // 기존에 나왔었지만, 앞 문자랑 동일하지 않음 (그룹 단어 탈락) 
        		else if (alpha[word[j]-'a'] == 1 && (word[j] != word[j-1])) {
        			check = false;
        			break;
        		}
        		
        	}
        	if (check == true) {
        		count++;
        	} else if (check == false) {
        		continue;
        	}
        	
        	
        }
        sb.append(count);
        System.out.println(count);
        
        
        
//        int n = Integer.parseInt(in.readLine());
//        int count = 0;
//
//        for (int i = 0; i < n; i++) {
//            int[] array = new int[123];
//            Arrays.fill(array, 0);
//            String s = in.readLine();
//            for (int j = 0; j < s.length(); j++) {
//                if (array[s.charAt(j)] == 1) {
//                    break;
//                }
//                array[s.charAt(j)] = 1;
//                while (j + 1 != s.length() && s.charAt(j + 1) == s.charAt(j)) {
//                    j++;
//                }
//                if (j == s.length() - 1) {
//                    count++;
//                }
//            }
//
//        }
//        System.out.println(count);

    }
}
