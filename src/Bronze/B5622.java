package Bronze;

import java.io.*;
import java.util.*;

public class B5622 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        String[] s = st.nextToken().split("");
        String[] telphone = {"ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"};
        int count = 0; 
        
        for (String s1: s) {
        	for (int i = 0; i < 8; i++) {
        		if (telphone[i].contains(s1)) {
        			count += (i + 3);
        		}
        	}
        }
        System.out.println(count);
        
        
//        String[] split = in.readLine().split("");
//
////        String[] telphone = new String[8];
//        int count = 0;
//        String[] telphone = {"ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"};
////        for (int i = 0; i < split.length; i++) {
//        for (String s : split) {
//            for (int j = 0; j < 8; j++) {
//                if (telphone[j].contains(s)) {
//                    count += (3 + j);
//                    break;
//                }
//            }
//        }
//        System.out.println(count);
    }
}
