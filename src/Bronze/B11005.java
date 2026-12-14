package Bronze;

import java.util.*;
import java.io.*;

public class B11005 {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());
		
		int mok = N;
		int namu = N % B;
		String result =  "";
		
		while (mok != 0 ) {			
			if (namu >= 10) {
				result += (char)('A' + namu - 10);
			} else {
				result += (char)('0' + namu);
			}
			
			mok = mok / B;
			namu = mok % B;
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
