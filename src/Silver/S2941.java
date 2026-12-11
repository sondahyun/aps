package Silver;

import java.io.*;
import java.util.*;

public class S2941 {
	public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        String s = st.nextToken();
        
        if (s.contains("c=")) {
        	s = s.replace("c=", "*");
        } 
        if (s.contains("c-")) {
        	s = s.replace("c-", "*");
        } 
        if (s.contains("dz=")) {
        	s = s.replace("dz=", "*");
        } 
        if (s.contains("d-")) {
        	s = s.replace("d-", "*");
        } 
        if (s.contains("lj")) {
        	s = s.replace("lj", "*");
        } 
        if (s.contains("nj")) {
        	s = s.replace("nj", "*");
        } 
        if (s.contains("s=")) {
        	s = s.replace("s=", "*");
        } 
        if (s.contains("z=")) {
        	s = s.replace("z=", "*");
        }
    	if (s.contains("-")) {
        	s = s.replace("-", "");
    	}
        if (s.contains("=")) {
        	s = s.replace("=", "");
        }
        
//        int count = 0;
//        for (int i = 0; i < s.length(); i++) {
//        	if (s.charAt(i) == '*') {
//        		count++;
//        	}
//        }
        sb.append(s.length());
        System.out.println(sb);
        
////        String s = in.readLine();
////
////        // 겹치는 패턴("dz=")을 먼저 처리
////        s = s.replace("dz=", "#");
////        s = s.replace("c=", "#")
////                .replace("c-", "#")
////                .replace("d-", "#")
////                .replace("lj", "#")
////                .replace("nj", "#")
////                .replace("s=", "#")
////                .replace("z=", "#");
////
////        System.out.println(s.length());
//
//        String s = in.readLine();
//        int count = 0;
//        for (int i = 0; i < s.length(); i++) {
//            // 기본형에서는 equals 사용 불가능
//            if (s.charAt(i) == 'c') {
//                if (i+1 != s.length() && s.charAt(i+1) == '-') {
//                    count++;
//                    i++;
//                    continue;
//                } else if (i+1 != s.length() && s.charAt(i+1) == '=') {
//                    count++;
//                    i++;
//                    continue;
//                }
//                count++;
//            } else if (s.charAt(i) == 'd') {
//                if (i+1 != s.length() && s.charAt(i+1) == 'z') {
//                    if (i+2 != s.length() && s.charAt(i+2) == '=') {
//                        i += 2;
//                        count++;
//                        continue;
//                    } else {
//                        count++;
//                        continue;
//                    }
//                } else if (i+1 != s.length() && s.charAt(i+1) == '-') {
//                    i++;
//                    count++;
//                    continue;
//                }
//                count++;
//            } else if (s.charAt(i) == 'l') {
//                if (i+1 != s.length() && s.charAt(i+1) == 'j') {
//                    count++;
//                    i++;
//                    continue;
//                }
//                count++;
//            } else if (s.charAt(i) == 'n') {
//                if (i+1 != s.length() && s.charAt(i+1) == 'j') {
//                    count++;
//                    i++;
//                    continue;
//                }
//                count++;
//            } else if (s.charAt(i) == 's') {
//                if (i+1 != s.length() && s.charAt(i+1) == '=') {
//                    count++;
//                    i++;
//                    continue;
//                }
//                count++;
//            } else if (s.charAt(i) == 'z') {
//                if (i+1 != s.length() && s.charAt(i+1) == '=') {
//                    count++;
//                    i++;
//                    continue;
//                }
//                count++;
//            } else {
//                count++;
//            }
//        }
//        System.out.println(count);

    }
}
