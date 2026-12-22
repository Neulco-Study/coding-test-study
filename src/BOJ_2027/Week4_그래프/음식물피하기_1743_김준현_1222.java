package BOJ_2027.Week4_그래프;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

// 2026.12.22(화)
public class 음식물피하기_1743_김준현_1222 {
	static int N, M, K;
	static int[] dr = {0, 0, -1, 1};
	static int[] dc = {1, -1, 0, 0};
	static boolean[][] visited;
	static boolean[][] food;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken()); // 세로 길이
		M = Integer.parseInt(st.nextToken()); // 가로 길이
		K = Integer.parseInt(st.nextToken()); // 음식물 쓰레기의 개수
		food = new boolean[N + 1][M + 1];
		visited = new boolean[N + 1][M + 1];

		for (int i = 1; i <= K; i++) {
			st = new StringTokenizer(br.readLine());
			int r = Integer.parseInt(st.nextToken()); // 위에서부터가 기준
			int c = Integer.parseInt(st.nextToken()); // 왼쪽에서부터가 기준
			food[r][c] = true; // 음식물 존재
		}

		int maxSize = 0;
		for (int r = 1; r <= N; r++) {
			for (int c = 1; c <= M; c++) {
				if(food[r][c] && !visited[r][c]) {
					int size = bfs(r,c);
					maxSize = Math.max(maxSize, size);
				}
			}
		}
		System.out.println(maxSize);
	}

	private static int bfs(int startR, int startC) {
		Queue<int[]> q = new ArrayDeque<>();
		q.offer(new int[] {startR, startC});
		visited[startR][startC] = true;

		int size = 1;

		while (!q.isEmpty()) {
			int[] cur = q.poll();
			int curR = cur[0];
			int curC = cur[1];

			for (int i = 0; i < 4; i++) {
				int nR = curR + dr[i];
				int nC = curC + dc[i];

				if (nR >= 1 && nR <= N && nC >= 1 && nC <= M) {
					if (food[nR][nC] && !visited[nR][nC]) {
						visited[nR][nC] = true;
						q.offer(new int[] {nR, nC});
						size++;
					}
				}
			}
		}
		return size;
	}
}