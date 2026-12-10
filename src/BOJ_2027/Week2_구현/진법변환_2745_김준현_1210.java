package BOJ_2027.Week2_구현;

import java.io.*;
import java.util.*;

// 2026.12.10
// 풀이시간: 30분
public class 진법변환_2745_김준현_1210 {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		String N = st.nextToken(); // ZZZZZ
		int B = Integer.parseInt(st.nextToken()); // 36진법

		int sum = 0; // 계산한 10진수 결과를 누적하는 변수

		for(int i = 0 ; i < N.length(); i++){ // 여기서, 맨오른쪽 부터 계산!
			char c = N.charAt(i);
			int value;

			if ('A' <= c && c<= 'Z') {
				value = c - 'A' + 10;
			} else {
				value = c - '0';
			}
			sum = (sum * B) + value;
		}

		System.out.println(sum);
	}
}
