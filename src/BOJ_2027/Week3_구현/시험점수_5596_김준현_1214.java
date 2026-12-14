package BOJ_2027.Week3_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 시험점수_5596_김준현_1214 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int maxScore = 0;

		for (int i = 0; i < 2; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int total = 0;

			for (int j = 0; j < 4; j++) {
				total += Integer.parseInt(st.nextToken());
			}

			maxScore = Math.max(maxScore, total);
		}

		System.out.println(maxScore);
	}
}
