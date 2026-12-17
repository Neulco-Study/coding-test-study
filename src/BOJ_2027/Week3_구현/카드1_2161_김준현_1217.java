package BOJ_2027.Week3_구현;

import java.util.*;
import java.io.*;

public class 카드1_2161_김준현_1217 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());
		Deque<Integer> q = new ArrayDeque<>();

		for (int i = 1; i <= N ; i++) {
			q.addLast(i);
		}

		while(!q.isEmpty()) {
			int num = q.pollFirst();
			sb.append(num).append(" ");

			if(!q.isEmpty()) {
				q.addLast(q.pollFirst());
			}
		}

		System.out.print(sb);
	}
}
