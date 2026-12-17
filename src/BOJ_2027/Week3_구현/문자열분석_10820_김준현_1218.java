package BOJ_2027.Week3_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 문자열분석_10820_김준현_1218 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		String line;
		while ((line = br.readLine()) != null) {
			int a = 0; //소문자
			int b = 0; //대문자
			int c = 0; //숫자
			int d = 0; //공백
			for (int i = 0; i < line.length(); i++) {
				char ch = line.charAt(i);
				if (ch >= 'A' && ch <= 'Z') { // 대문자
					b++;
				} else if (ch >='a' && ch <= 'z') {
					a++;
				} else if (ch >= '0' && ch <= '9') {
					c++;
				} else if (ch == ' ') {
					d++;
				}
			}
			sb.append(a).append(" ")
				.append(b).append(" ")
				.append(c).append(" ").
				append(d).append("\n");
			System.out.println(a + " " + b + " " + c + " " + d);
		}
		System.out.print(sb);
	}
}

// 한 줄을 읽어서 line에 저장하고, 방금 읽은 값이 null 이 아닌지 검사