package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

// 2026.11.30
// 풀이시간 : 15분
public class 스택2_28278_김준현_1130 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		Deque<Integer> q = new ArrayDeque<>();
		StringBuilder sb = new StringBuilder();

		while (N-- > 0) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int command = Integer.parseInt(st.nextToken());

			if (command == 1) {
				int num = Integer.parseInt(st.nextToken());
				q.addLast(num);
			} else if (command == 2) {
				if(!q.isEmpty()) {
					sb.append(q.pollLast()).append('\n');
				} else {
					sb.append(-1).append('\n');
				}
			} else if (command == 3) {
				sb.append(q.size()).append('\n');
			} else if (command == 4) {
				if(!q.isEmpty()) {
					sb.append(0).append('\n');
				} else {
					sb.append(1).append('\n');
				}
			} else {
				if(!q.isEmpty()) {
					sb.append(q.peekLast()).append('\n');
				} else{
					sb.append(-1).append('\n');
				}
			}
		}
		System.out.println(sb);
	}
}
