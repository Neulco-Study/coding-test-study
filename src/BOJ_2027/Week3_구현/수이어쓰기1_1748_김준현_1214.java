package BOJ_2027.Week3_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 수이어쓰기1_1748_김준현_1214 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int start = 1; // 현재 자릿수 구간의 시작
		int digit = 1; // 현재 구간의 자릿수
		int total = 0;

		// 현재 자릿수 구간의 끝 구하기
		// N과 구간의 끝 중 더 작은 값 선택
		// (현재 구간의 숫자 개수) x digit을 total에 더하기
		while (start <= N) {
			int end = Math.min(N, start * 10 - 1);
			total += (end - start + 1) * digit;
			start *= 10;	// 다음 자릿수 구간으로 이동
			digit++;			// 숫자의 자릿수 1 증가
		}

		System.out.println(total);
	}
}