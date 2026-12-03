package BOJ_2027.Week1_자료구조;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class 카드2_2164_김준현_1203 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		Deque<Integer> q = new ArrayDeque<>();

		for (int i = N; i >= 1; i--) { // N : 6
			q.addLast(i); // 큐
		} // 6 5 4 3 2 1

		while (q.size() > 1) {
			q.pollLast();
			q.addFirst(q.pollLast());
		}

		System.out.println(q.pollFirst());
	}
}
