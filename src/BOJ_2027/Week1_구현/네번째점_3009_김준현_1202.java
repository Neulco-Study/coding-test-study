package BOJ_2027.Week1_구현;

import java.io.*;
import java.util.*;

// 2026.12.02
// 풀이시간 : 15분
public class 네번째점_3009_김준현_1202 {
	public static void main(String[] args) throws IOException{
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int[] x = new int[3];
		int[] y = new int[3];

		for (int i = 0; i < 3; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			x[i] = Integer.parseInt(st.nextToken());
			y[i] = Integer.parseInt(st.nextToken());
		}

		int resultX = findUnique(x);
		int resultY = findUnique(y);
		System.out.print(resultX + " " + resultY);
	}

	private static int findUnique(int[] arr) {
		if(arr[0] == arr[1]) {
			return arr[2];
		} else if(arr[0] == arr[2]) {
			return arr[1];
		} else {
			return arr[0];
		}
	}
}
