package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

// 2026.12.01
// 풀이시간 : 30분
public class 균형잡힌세상_4949_김준현_1201 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		String line = br.readLine();

		while (line != null) {
			// 종료 조건 검사
			if(line.equals(".")) {
				break;
			}

			boolean isValid = true;
			Deque<Character> q = new ArrayDeque<>();
			char[] cArr = line.toCharArray();

			// 괄호 검사
			for (char c : cArr) {
				if (c == '(' || c == '[') { // 여는 괄호
					q.addLast(c);

				} else if (c == ')' || c == ']') { // 닫는 괄호
					if (!q.isEmpty()) { // 덱이 비지 않은 경우
						if (q.peekLast() == '(' && c == ')') {
							q.pollLast();
						} else if (q.peekLast() == '[' && c == ']') {
							q.pollLast();
						} else {
							// 괄호의 종류가 일치하지 않는 경우
							isValid = false;
							break;
						}
					} else { // 덱이 빈 경우
						isValid = false;
						break;
					}
				}
			}

			// yes/no 기록
			if (isValid && q.isEmpty()) {
				sb.append("yes").append("\n");
			} else {
				sb.append("no").append("\n");
			}

			// 다음 줄 읽기
			line = br.readLine();
		}
		System.out.println(sb);
	}
}
