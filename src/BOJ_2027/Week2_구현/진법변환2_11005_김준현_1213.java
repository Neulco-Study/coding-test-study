package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 진법변환2_11005_김준현_1213 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();

		int N = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());

		while (N > 0) {
			int remainder = N % B; // 나머지

			//나머지가 0~9
			if (remainder >= 0 && remainder <= 9) {
				char c = (char) ('0' + remainder);
				sb.append(c);
			} else {//나머지가 10~35
				char c = (char) ('A' + (remainder - 10));
				sb.append(c);
			}
			N = N / B;
		}

		System.out.print(sb.reverse());
	}
}
