package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

// 2026.12.03
// 풀이시간: 50분
public class 풍선터뜨리기_2346_김준현_1204 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int N = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());

		Deque<int[]> q = new ArrayDeque<>(); // 배열 집어넣기

		for (int i = 1; i <= N; i++) { // 풍선번호와 이동 숫자를 함께 저장
			int move = Integer.parseInt(st.nextToken());
			q.addLast(new int[] {i, move});
		}

		while (!q.isEmpty()) {
			int[] current = q.pollFirst(); // 현재 풍선 제거
			int index = current[0]; // 풍선 번호
			int move = current[1];  // 이동 숫자

			sb.append(index); // 풍선 번호 출력

			if (q.isEmpty()) {
				break; // 마지막 풍선이면 종료
			}

			sb.append(" ");

			if (move > 0) { // 이동 숫자가 양수 -> 오른쪽 방향 회전
				for (int i = 0; i < move - 1; i++) {
					q.addLast(q.pollFirst()); // 맨 앞 원소를 맨 뒤로 이동
				}
			} else { // 이동 숫자가 음수 -> 왼쪽 방향 회전
				for (int i = 0; i < -move; i++) {
					q.addFirst(q.pollLast()); // 맨 뒤 원소를 맨 앞으로 이동
				}
			}
		}
		System.out.print(sb);
	}
}
