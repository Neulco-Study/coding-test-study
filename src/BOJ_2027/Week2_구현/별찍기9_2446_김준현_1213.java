package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 별찍기9_2446_김준현_1213 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());

		// 1. 위쪽 절반: 별이 줄어드는 구간
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < i; j++) {
				sb.append(" ");
			}
			for (int k = 0; k < (2 * N - 1) - (2 * i); k++) {
				sb.append("*");
			}
			sb.append("\n");
		}

		// 2. 아래쪽 절반: 별이 늘어나는 구간
		for (int i = N - 2; i >= 0; i--) {
			for (int j = 0; j < i; j++) {
				sb.append(" ");
			}
			for (int k = (2 * N - 1) - (2 * i); k > 0 ; k--) {
				sb.append("*");
			}
			sb.append("\n");
		}

		System.out.print(sb);
	}
}
