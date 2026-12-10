package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 2026.12.10
// 풀이시간: 10분 (자료형 이슈)
public class 사파리월드_2420_김준현_1210 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		long N = Long.parseLong(st.nextToken());
		long M = Long.parseLong(st.nextToken());

		long result = N - M;
		long total = Math.abs(result);
		System.out.println(total);
	}
}
