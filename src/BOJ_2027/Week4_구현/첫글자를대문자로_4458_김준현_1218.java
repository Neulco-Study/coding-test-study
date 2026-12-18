package BOJ_2027.Week4_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 첫글자를대문자로_4458_김준현_1218 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());

		for (int i = 0; i < N; i++) {
			String line = br.readLine();
			sb.append(Character.toUpperCase(line.charAt(0)))
				.append(line.substring(1))
				.append(("\n"));

		}
		System.out.print(sb);
	}
}

/*
public class 첫글자를대문자로_4458_김준현_1218 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());

		for (int i = 0; i < N; i++) {
			String line = br.readLine();
			char[] arr = line.toCharArray();
			arr[0] = Character.toUpperCase(arr[0]);
			line = String.valueOf(arr);
			sb.append(line).append("\n");
		}
		System.out.print(sb);
	}
}
*/
