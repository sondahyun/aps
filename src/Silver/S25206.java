package Silver;

import java.io.*;
import java.util.*;

public class S25206 {
	public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        Double[] score_array = {4.5, 4.0, 3.5, 3.0, 2.5, 2.0, 1.5, 1.0, 0.0};
        String[] grade_array = {"A+", "A0", "B+", "B0", "C+", "C0", "D+", "D0", "F"};

        double sum = 0;
        double count = 0;
        
        for (int i = 0; i < 20; i++) {
           StringTokenizer st = new StringTokenizer(in.readLine());
           String name = st.nextToken();
    
           // 학점 
           double score = Double.parseDouble(st.nextToken());
           // 과목 평점 
           String grade = st.nextToken();
           
           if (grade.equals("P")) {
        	   continue;
           }
           count += score;
           for(int j = 0; j < 9; j++) {
        	   if (grade.equals(grade_array[j])) {
        		   sum += (score_array[j] * score);
        		   break;
        	   }
           }

        }
        sb.append(String.format("%5f", sum/count));
        System.out.println(sb);
    }
}
