package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

// 스택
public class 제로_10773_김준현_1130 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int K = Integer.parseInt(br.readLine());
		Deque<Integer> q = new ArrayDeque<>();
		StringBuilder sb = new StringBuilder();

		while (K-- > 0) {
			int num = Integer.parseInt(br.readLine());
			if(num != 0) {
				q.addLast(num);
			} else {
				q.pollLast();
			}
		}

		int sum = 0;
		while(!q.isEmpty()) {
			sum += q.pollLast();
		}
		sb.append(sum);
		System.out.println(sb);
	}
}
