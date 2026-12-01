package BOJ_2027.Week1_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 2026.12.01
// 풀이시간: 15분
public class 덩치_7568_김준현_1201 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());
		int[][] arr = new int[N][2];

		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			arr[i][0] = Integer.parseInt(st.nextToken()); // 몸무게
			arr[i][1] = Integer.parseInt(st.nextToken()); // 키
		}

		for(int i = 0; i < N; i++) {
			int rank = 1;

			for(int j = 0; j < N; j++) {
				// i번째 사람과 j번째 사람 비교
				if(arr[j][0] > arr[i][0] && arr[j][1] > arr[i][1]) {
					rank++; // j번째 사람이 더 크다면 rank 증가
				}
			}
			// i번째 사람의 순위 출력
			sb.append(rank).append(' ');
		}
		System.out.print(sb);
	}
}
