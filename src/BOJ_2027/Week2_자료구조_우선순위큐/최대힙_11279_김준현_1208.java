package BOJ_2027.Week2_자료구조_우선순위큐;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;

// 2026.12.8
// 풀이시간: 10분
public class 최대힙_11279_김준현_1208 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());

		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); // 최대힙(최댓값 제거 우선)

		while (N-- > 0) {
			int num = Integer.parseInt(br.readLine());
			if (num == 0) {
				if(pq.isEmpty()) {
					sb.append(0).append("\n");
				} else{
					sb.append(pq.poll()).append("\n");
				}
			} else {
				pq.add(num);
			}
		}
		System.out.print(sb);
	}
}
