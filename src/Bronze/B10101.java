package Bronze;

import java.io.*;
import java.util.*;

public class B10101 {
    public static int A;
    public static int B;
    public static int C;
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        A = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(in.readLine());
        B = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(in.readLine());
        C = Integer.parseInt(st.nextToken());
        
        
        if (A + B + C != 180) {
        	sb.append("Error");
            System.out.println(sb);
            return;
        } else if (A + B + C == 180){
        	if (A == B && B == C) {
            	sb.append("Equilateral");
                System.out.println(sb);
                return;
            } else if (A != B && B != C && C != A) {
            	sb.append("Scalene");
                System.out.println(sb);
                return;
            } else if (A == B || B == C || C == A) {
            	sb.append("Isosceles");
                System.out.println(sb);
                return;
            }
        }
        
        
    }
}
