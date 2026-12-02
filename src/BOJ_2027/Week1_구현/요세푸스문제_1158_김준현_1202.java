package BOJ_2027.Week1_구현;

import java.util.*;
import java.io.*;

// 큐 + 시뮬레이션
// 2026.12.02
// 풀이시간 : 30분
public class 요세푸스문제_1158_김준현_1202 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		Deque<Integer> q = new ArrayDeque<>();

		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		sb.append("<");

		for (int i = 1; i <= N; i++) {
			q.addLast(i);
		}

		while(!q.isEmpty()) {
			for (int i = 1; i < K; i++) {
				q.addLast(q.pollFirst()); // 큐 회전
			} // K번째 사람을 제거하기 전까지 앞의 사람들을 뒤로 이동시킨다.

			// K번째 사람 제거 후, 번호 기록
			sb.append(q.pollFirst());
			if(!q.isEmpty()) {
				sb.append(", ");
			}
		}
		sb.append(">");
		System.out.print(sb);
	}
}



