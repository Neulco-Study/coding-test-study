package BOJ_2027.Week5_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 2026.12.23(수)
public class 우유축제_14270_김준현_1223 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());

		StringTokenizer st = new StringTokenizer(br.readLine());
		int count = 0;
		int nextMilk = 0; // 현재 내가 마셔야 하는 우유
		int[] arr = new int[N + 1];

		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(st.nextToken());
			arr[i] = num; // 현재 가게에서 판매하는 우유
		}

		for (int i = 0; i < N; i++) {
			if (arr[i] == nextMilk) {
				count++;

				if(nextMilk == 0) {
					nextMilk = 1;
				} else if(nextMilk == 1) {
					nextMilk = 2;
				} else if(nextMilk == 2) {
					nextMilk = 0;
				}
			}
		}
		System.out.print(count);
	}
}
