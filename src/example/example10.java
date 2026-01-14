package example;

import java.util.Scanner;

public class example10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 1. Scanner를 이용하여 용돈 금액을 입력받으세요.
		 * 2. 용돈을 3명에게 똑같이 나눠줍니다.
		 * 3. 한 명당 받는 금액을 계산하세요.
		 * 4. 나머지 금액을 계산하세요.
		 * 5. 나머지 금액이 있으면 "나머지 ○원은 저금하세요!", 
		 *    없으면 "딱 떨어집니다!"를 출력하세요.
		 * 6. 삼항연산자를 사용하세요.
		 */
          
		Scanner scan=new Scanner(System.in);
		System.out.println("용돈금액: ");
		int money=scan.nextInt();
		System.out.println("------------------");
		int people=3;
				
		int result=money/people;
		System.out.println("인당 지급: "+result);
	
		int result2=money%3;
		System.out.println("남은 돈: "+result2);
		System.out.println("------------------");
		
		String result3;
		result3= result2>0 ? "나머지 돈은 저금하세요!" : "딱 떨어집니다!";
		System.out.println(result3);
		
		System.out.println("------------------");
		
	}

}
