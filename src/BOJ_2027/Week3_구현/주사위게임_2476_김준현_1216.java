package BOJ_2027.Week3_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 주사위게임_2476_김준현_1216 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int N = Integer.parseInt(br.readLine());
		int price = 0;
		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int[] arr = new int[7]; // 주사위 기록 배열

			int num1 = Integer.parseInt(st.nextToken());
			int num2 = Integer.parseInt(st.nextToken());
			int num3 = Integer.parseInt(st.nextToken());
			arr[num1]++;
			arr[num2]++;
			arr[num3]++;

			boolean hasSame = false; // 주사위 수 2개 이상 판별 변수

			for (int j = 1; j <= 6; j++) {
				if (arr[j] == 3) {
					hasSame = true;
					price = Math.max(price, 10000 + j * 1000);
				} else if (arr[j] == 2) {
					hasSame = true;
					price = Math.max(price, 1000 + j * 100);
				}
			}

			if (!hasSame) {
				int maxNum = Math.max(num1, Math.max(num2, num3));
				price = Math.max(price, maxNum * 100);
			}
		}
		System.out.println(price);
	}
}

