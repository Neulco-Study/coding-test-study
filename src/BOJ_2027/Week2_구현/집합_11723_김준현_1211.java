package BOJ_2027.Week2_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.*;
import java.util.*;

// 2026.12.11
// 풀이시간: 20분
public class 집합_11723_김준현_1211 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int M = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();
		boolean[] set = new boolean[21];

		for (int i = 0; i < M; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String command = st.nextToken();

			if(command.equals("add")) {
				int num = Integer.parseInt(st.nextToken());
				set[num] = true;
			}
			else if(command.equals("remove")) {
				int num = Integer.parseInt(st.nextToken());
				set[num] = false;
			}
			else if(command.equals("check")) {
				int num = Integer.parseInt(st.nextToken());
				if(set[num]) sb.append(1).append("\n");
				else sb.append(0).append("\n");
			}
			else if(command.equals("toggle")) {
				int num = Integer.parseInt(st.nextToken());
				if(set[num]) set[num] = false;
				else set[num] = true;
			}
			else if(command.equals("all")) {
				for (int j = 1; j <= 20; j++) {
					set[j] = true;
				}
				// Arrays.fill(set, true);
			}
			else if(command.equals("empty")) {
				for (int j = 1; j <= 20; j++) {
					set[j] = false;
				}
				// Arrays.fill(set, false);
			}
		}
		System.out.print(sb);
	}
}