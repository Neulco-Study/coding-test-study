package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

// 스택
// 풀이시간 : 30분
public class 괄호_9012_김준현_1130 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();

		while (T-- > 0) {
			Deque<Character> q = new ArrayDeque<>();
			boolean isValid = true;
			String line = br.readLine();
			char[] cArr = line.toCharArray(); // char 형 배열

			for (char c : cArr) {
				if (c == '(') { // 여는 괄호 처리
					q.addLast(c);
				} else { // 닫는 괄호 처리
					if (!q.isEmpty()) {
						q.pollLast();
					} else {
						// 비어있다면?
						isValid = false; // 잘못된 괄호
						break;
					}
				}
			}

			if(isValid && q.isEmpty()) {
				sb.append("YES").append("\n");
			} else {
				sb.append("NO").append("\n");
			}
		}
		System.out.println(sb);
	}
}
