package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

// 2026.12.11
// 풀이시간: 10분
public class 알파벳개수_10808_김준현_1211 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		String S = br.readLine(); // 알파벳 소문자 26개
		int[] arr = new int[26]; // 0 ~ 25
		Arrays.fill(arr, 0);

		for (int i = 0; i < S.length(); i++) {
			char c = S.charAt(i);
			int idx = c - 'a';
			arr[idx]++;
		}

		for (int j : arr) {
			sb.append(j).append(" ");
		}
		System.out.print(sb);
	}
}
