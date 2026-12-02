package BOJ_2027.Week1_구현;

import java.io.InputStreamReader;
import java.io.*;
import java.util.*;

public class 최댓값_2566_김준현_1202 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int max = Integer.MIN_VALUE;
		int x = 0;
		int y = 0;
		for (int i = 1; i <= 9; i++) { // 행
			StringTokenizer st = new StringTokenizer(br.readLine());
			for (int j = 1; j <= 9; j++) { // 열
				int num = Integer.parseInt(st.nextToken());
				if(max < num) {
					max = num;
					x = i;
					y = j;
				}
			}
		}
		System.out.println(max);
		System.out.println(x + " " +  y);

	}
}
