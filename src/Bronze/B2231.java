package Bronze;

import java.io.*;

public class B2231 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int answer = 0;

        for (int i = 1; i < N; i++) {
            int sum = i;      // 분해합 = 자기 자신 +
            int num = i;
            while (num > 0) {
                sum += num % 10;   // 각 자리수
                num /= 10;
            }

            if (sum == N) {
                answer = i;
                break;   // 작은 수부터 보니까 처음 찾은 게 가장 작은 생성자
            }
        }

        System.out.println(answer);
    }
}