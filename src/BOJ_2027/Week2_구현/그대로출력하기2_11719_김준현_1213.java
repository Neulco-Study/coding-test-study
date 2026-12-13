package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 그대로출력하기2_11719_김준현_1213 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  	StringBuilder sb = new StringBuilder();
		String line;

		while((line = br.readLine()) != null) {
			sb.append(line).append("\n");
			//System.out.println("현재 저장된 값: " + sb);
		}
		System.out.print(sb);
	}
}
