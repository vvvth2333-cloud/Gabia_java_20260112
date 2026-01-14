package example;

import java.util.Scanner;

public class example06 {

	public static void main(String[] args) {
		// 한 자릿수 숫자를 입력받아 (scan)
				// 숫자가 짝수인지 홀수인지 출력하는 프로그램(삼항 연산자 사용)
		
		Scanner scan = new Scanner(System.in);
        System.out.println("한자릿수숫자입력: ");
        int number=scan.nextInt();
		
		String result=(number % 2 ==0)? "짝수":"홀수";
		System.out.println(result);
		
		
	    
	    
	}

}
