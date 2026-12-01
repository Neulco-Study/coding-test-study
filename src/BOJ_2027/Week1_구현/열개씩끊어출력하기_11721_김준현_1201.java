package BOJ_2027.Week1_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// 2026.12.01
// 풀이시간 5분
public class 열개씩끊어출력하기_11721_김준현_1201 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		String line = br.readLine();
		char[] cArr = line.toCharArray();
		int count = 0;

		for (char c : cArr) {
			sb.append(c);
			count++;

			if (count == 10) {
				sb.append("\n");
				count = 0;
			}
		}

		System.out.print(sb);
	}
}
