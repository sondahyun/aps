package Bronze;

import java.io.*;
import java.util.*;

public class B2908 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        String A = st.nextToken();
        String B = st.nextToken();
        
        String newA = "" + A.charAt(2) + A.charAt(1) + A.charAt(0) + "";
        String newB = "" + B.charAt(2) + B.charAt(1) + B.charAt(0) + "";

        int newAin = Integer.parseInt(newA);
        int newBin = Integer.parseInt(newB);
        
        if (newAin > newBin) {
            sb.append(newA);
        } else {
            sb.append(newB);

        }
        
        System.out.println(sb);
        
//        String[] split = in.readLine().split(" ");
//
//        String num1 = split[0];
//        String num2 = split[1];
//
//        String new_num1 = num1.charAt(2) + num1.substring(1,2) + num1.substring(0,1);
//        String new_num2 = num2.charAt(2) + num2.substring(1,2) + num2.substring(0,1);
//
//        if (Integer.parseInt(new_num1) > Integer.parseInt(new_num2)) {
//            System.out.println(new_num1);
//        } else {
//            System.out.println(new_num2);
//        }


    }
}
