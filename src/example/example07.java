package example;

import java.util.Scanner;

public class example07 {

	public static void main(String[] args) {
		// 두 개의 숫자를 입력 받아서 첫 번째(num1) 숫자가 두 번째(num2) 숫자보다
				// 큰지 여부를 출력하는 프로그램을 작성하세요.
		
		Scanner scan = new Scanner(System.in);
        System.out.println("첫 번째 숫자: ");
        int num1=scan.nextInt();
        
        System.out.println("두 번째 숫자: ");
        int num2=scan.nextInt();
        
        String result;
		result= num1>num2 ? "크다" : "작다";
		System.out.println(result);	
		System.out.println("-------------------");
		
		//관계연산
		boolean isGreaterThen=num1>num2; 
		System.out.println("첫번째 숫자가 두번째 숫자보다 큰가?" + isGreaterThen);
		
		//삼항 연산자
		String greater= isGreaterThen ? "첫번째 숫자가 큼":"두번째 숫자가 큼";
		System.out.println(greater);
		
		//boolean(관계연산) = true or false , 삼항연산 = 한글로 true or false 알림
	}

}
