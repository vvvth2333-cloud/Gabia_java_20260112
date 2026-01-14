package example;

import java.util.Scanner;

public class example12 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 100m 달리기 기록(초)을 입력받으세요.
		 * 2. 기록에 따라 등급을 판정하세요.
		 *    - 12초 미만: "올림픽 선수급!"
		 *    - 15초 미만: "운동선수급!"
		 *    - 15초 이상: "일반인 수준"
		 * 3. 입력받은 기록이 짝수인지 홀수인지도 판별하세요.
		 * 4. 두 개의 삼항연산자를 각각 사용하세요.
		 */
		
		Scanner scan=new Scanner(System.in);
		System.out.println("기록(초): ");
		int record=scan.nextInt();
		
		boolean second = record<12;
		String result = record<12 ? "올림픽 선수급" : record>=15? "일반인 수준":"운동선수급";
		System.out.println("등급: "+ result);
		System.out.println("--------------");
		
		String result2=(record % 2 ==0)? "짝수입니다":"홀수입니다";
		System.out.println("기록분석: "+ result2);
	}

}
