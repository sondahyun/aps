package Bronze;

import java.util.*;
import java.io.*;

public class B11005 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken()); // 60466175
		int B = Integer.parseInt(st.nextToken()); // 36
		
		int mok = N; // 몫 
		int namu; // 나머지 
		String result =  "";
		
		while (mok != 0 ) {	
			namu = mok % B;
			mok = mok / B;
			if (namu >= 10) {
				result += (char)('A' + namu - 10);
			} else {
				result += (char)('0' + namu);
			}
		}
//		if (namu >= 10) {
//			result += (char)('A' + namu - 10);
//		} else {
//			result += (char)('0' + namu);
//		}
		
		sb.append(result);
		sb.reverse();
		System.out.println(sb);
	}

}
