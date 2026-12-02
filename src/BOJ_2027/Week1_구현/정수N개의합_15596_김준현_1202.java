package BOJ_2027.Week1_구현;

// 2026.12.02
// 풀이시간 :
public class 정수N개의합_15596_김준현_1202 {
	long sum(int[] a) {
		long ans = 0;

		for(int num : a) {
			ans += num;
		}

		return ans;
	}
}
