package BOJ_2027.Week1_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 2026.12.03
public class 세로읽기_10798_김준현_1203 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		String[] arr = new String[5];

		for (int i = 0; i < 5; i++) {
			arr[i] = br.readLine();
		}

		for (int col = 0; col < 15; col++) {
			for (int row = 0; row < 5; row++) {
				if (col < arr[row].length()) {
					sb.append(arr[row].charAt(col));
				}
			}
		}

		System.out.print(sb);
	}
}
