package example;

import java.util.Scanner;

public class example11 {

	public static void main(String[] args) {
		 /* 1. Scanner를 이용하여 나이를 입력받으세요.
		 * 2. 나이에 따라 관람 가능한 영화 등급을 판정하세요.
		 *    - 19세 이상: "청소년 관람불가 영화 가능"
		 *    - 15세 이상 19세 미만: "15세 이상 영화 가능"
		 *    - 15세 미만: "전체 관람가 영화만 가능"
		 * 3. 중첩 삼항연산자를 사용하세요.
		 * 4. 추가로 성인인지(19세 이상) 판별하는 boolean 변수를 만드세요.
		 */
		
		Scanner scan=new Scanner(System.in);
		System.out.println("나이: ");
		int age=scan.nextInt();
		
		boolean adult = age>=19;
		String result = age>=19 ? "청소년 관람불가 영화 가능" : age>=15? "15세 이상 영화 가능":"전체 관람가 영화만 가능";
		System.out.println(result);
		System.out.println("--------------");
		
		System.out.println("결론: "+ result);
		
		

	}

}
