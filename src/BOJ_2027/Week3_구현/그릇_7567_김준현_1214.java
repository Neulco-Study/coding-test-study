package BOJ_2027.Week3_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// 풀이시간: 5분
public class 그릇_7567_김준현_1214 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String line = br.readLine();
		char[] arr = line.toCharArray();
		int height = 10;

		// 이전 문자와 현재 문자를 비교하는 방식
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] == arr[i - 1]) {
				height += 5;
			} else {
				height += 10;
			}
		}

		System.out.println(height);
	}
}
