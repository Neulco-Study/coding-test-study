package BOJ_2027.Week4_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 만취한상범_6359_김준현_1221 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int T = Integer.parseInt(br.readLine()); // 2

		for (int i = 0; i < T; i++) {
			int n = Integer.parseInt(br.readLine()); // 5
			boolean[] rooms = new boolean[n + 1];

			for (int j = 1; j <= n; j++) { // 라운드 진행
				for (int k = j; k <= n; k += j) { // 각 라운드 안에서 무엇을 반복하는가?
					// k번방의 상태 변경
					if (rooms[k] == true) {
						rooms[k] = false;
					} else {
						rooms[k] = true;
					}
				}
			}

			int count = 0;
			for (int j = 1; j <= n; j++) {
				if (rooms[j] == true) {
					count++;
				}
			}
			sb.append(count).append("\n");
		}
		System.out.print(sb);
	}
}
