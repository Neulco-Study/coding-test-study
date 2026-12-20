package BOJ_2027.Week1_그래프;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Queue;
import java.util.StringTokenizer;

public class DFS와BFS_1260_김준현_1203 {
	static int N, M, V;
	static ArrayList<Integer>[] graph;
	static boolean[] visited;

	static void dfs(int cur) {
		visited[cur] = true;
		System.out.print(cur + " ");

		// 연결된 노드들만 탐색
		for (int next : graph[cur]) {
			if (!visited[next]) {
				dfs(next);
			}
		}
	}

	static void bfs() {
		Queue<Integer> q = new ArrayDeque<>();
		q.offer(V);
		visited[V] = true;

		// 현재 정점 출력
		while (!q.isEmpty()) {
			int cur = q.poll();
			System.out.print(cur + " ");

			for (int next : graph[cur]) {
				if (!visited[next]) {
					q.add(next);
					visited[next] = true;
				}
			}
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		V = Integer.parseInt(st.nextToken());

		graph = new ArrayList[N + 1];
		for (int i = 1; i <= N; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			graph[x].add(y);
			graph[y].add(x);
		}

		for (int i = 1; i <= N; i++) {
			Collections.sort(graph[i]); // 작은 번호부터 방문하기 위해 정렬
		}

		visited = new boolean[N + 1];
		dfs(V);
		System.out.println();

		Arrays.fill(visited, false); // == visited = new boolean[N+1]; // 초기화

		bfs();
	}
}

// 단, 방문할 수 있는 정점이 여러 개인 경우에는 정점 번호가 작은 것을 먼저 방문