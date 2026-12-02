package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class 덱2_28279_김준현_1202 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Deque<Integer> q = new ArrayDeque<>();
		int N = Integer.parseInt(br.readLine());

		while(N-- > 0) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int num = Integer.parseInt(st.nextToken());

			if (num == 1) {
				int input = Integer.parseInt(st.nextToken());
				q.addFirst(input);

			} else if(num == 2) {
				int input = Integer.parseInt(st.nextToken());
				q.addLast(input);

			} else if(num == 3) {
				if(!q.isEmpty()) {
					System.out.println(q.pollFirst());
				} else {
					System.out.println(-1);
				}

			} else if(num == 4) {
				if(!q.isEmpty()) {
					System.out.println(q.pollLast());
				} else {
					System.out.println(-1);
				}

			} else if(num == 5) {
				System.out.println(q.size());

			} else if(num == 6) {
				if(!q.isEmpty()) {
					System.out.println(0); // 안 비었으면 0 출력
				} else {
					System.out.println(1); // 비어있으면 1 출력
				}

			} else if(num == 7) {
				if(!q.isEmpty()) {
					System.out.println(q.peekFirst());
				} else {
					System.out.println(-1);
				}

			} else if(num == 8) {
				if(!q.isEmpty()) {
					System.out.println(q.peekLast());
				} else {
					System.out.println(-1);
				}

			}
		}

	}

}
