package Bronze;

import java.io.*;
import java.util.*;

public class B2738 {
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        int[][] A = new int[N][M];
        int[][] B = new int[N][M];
        int[][] result = new int[N][M];
        
        for (int i = 0; i < N; i++) {
    		st = new StringTokenizer(in.readLine());
        	for (int j = 0; j < M; j++) {
        		A[i][j] = Integer.parseInt(st.nextToken());
        	}
        }
        for (int i = 0; i < N; i++) {
    		st = new StringTokenizer(in.readLine());
        	for (int j = 0; j < M; j++) {
        		B[i][j] = Integer.parseInt(st.nextToken());
        	}
        }
        
        for (int i = 0; i < N; i++) {
        	for (int j = 0; j < M; j++) {
        		result[i][j] = A[i][j] + B[i][j];
        		sb.append(result[i][j]).append(" ");
        	}
        	sb.append("\n");
        }
        
        System.out.println(sb);
        
//        String[] split = in.readLine().split(" ");
//        int N = Integer.parseInt(split[0]);
//        int M = Integer.parseInt(split[1]);
//
//        A = new int[N][M];
//        B = new int[N][M];
//        C = new int[N][M];
//        for (int i = 0; i < N; i++) {
//            String[] s = in.readLine().split(" ");
//            for (int j = 0; j < M; j++) {
//                A[i][j] = Integer.parseInt(s[j]);
//            }
//        }
//
//        for (int i = 0; i < N; i++) {
//            String[] s = in.readLine().split(" ");
//            for (int j = 0; j < M; j++) {
//                B[i][j] = Integer.parseInt(s[j]);
//            }
//        }
//
//        for (int i = 0; i < N; i++) {
//            for (int j = 0; j < M; j++) {
//                C[i][j] = A[i][j] + B[i][j];
//            }
//        }
//
//        for (int i = 0; i < N; i++) {
//            for (int j = 0; j < M; j++) {
//                System.out.print(C[i][j] + " ");
//            }
//            System.out.println();
//        }
    }
}
