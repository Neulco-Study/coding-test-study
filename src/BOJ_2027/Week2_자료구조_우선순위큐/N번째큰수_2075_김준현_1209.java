package BOJ_2027.Week2_자료구조_우선순위큐;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class N번째큰수_2075_김준현_1209 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		int N = Integer.parseInt(br.readLine());

		for (int row = 0; row < N; row++) {
			StringTokenizer st = new StringTokenizer(br.readLine());

			for (int col = 0; col < N; col++) {
				int num = Integer.parseInt(st.nextToken());
				pq.add(num);

				if(pq.size() > N) { // 가장 큰 N개의 숫자만 유지
					pq.poll();
				}

			}
		}
		sb.append(pq.peek());
		System.out.print(sb);
	}
}
