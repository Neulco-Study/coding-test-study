package BOJ_2027.Week4_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 사과담기게임_2828_김준현_1222 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int J = Integer.parseInt(br.readLine()); // 떨어지는 사과의 개수

		int left = 1;
		int right = M;
		int move = 0; // 총 이동거리

		for (int i = 0; i < J; i++) {
			int apple = Integer.parseInt(br.readLine()); // 사과가 떨어지는 위치

			if (apple < left) {
				int distance = left - apple;
				move += distance;
				left -= distance;
				right -= distance;
			} else if (apple <= right) {
				// 이동하지 않음
			} else { // apple > right
				int distance = apple - right;
				move += distance;
				left += distance;
				right += distance;
			}
		}
		System.out.println(move);
	}
}
