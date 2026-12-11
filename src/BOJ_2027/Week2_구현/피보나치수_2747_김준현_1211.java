package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// 2026.12.11
// 풀이시간: 4분
public class 피보나치수_2747_김준현_1211 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());

		int[] arr = new int[N + 1];
		arr[0] = 0;
		arr[1] = 1;

		for (int i = 0; i < N - 1; i++) {
			arr[i + 2] = arr[i] + arr[i + 1];
		}
		System.out.println(arr[N]);
	}
}
