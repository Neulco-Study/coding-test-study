package BOJ_2027.Week4_구현;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 내학점을구해줘_10984_김준현_1222 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;
		int T = Integer.parseInt(br.readLine());

		while (T-- > 0) {
			int N = Integer.parseInt(br.readLine());
			double sum = 0;
			double GPA;
			int totalCount = 0;

			for (int i = 1; i <= N; i++) {
				st = new StringTokenizer(br.readLine());
				int C = Integer.parseInt(st.nextToken()); // 학점 C : 3
				double G = Double.parseDouble(st.nextToken()); // 성적 G  : 4.3

				totalCount += C; // 11
				sum += C * G;
			}
			GPA = Math.round((sum / totalCount) * 10) / 10.0;
			sb.append(totalCount).append(" ").append(GPA).append("\n");
		}
		System.out.print(sb);
	}
}
