package example;

import java.util.Scanner;

public class example4 {

	public static void main(String[] args) {
		/*
		 1. Scanner를 이용하여 값을 입력받아서 양수인지 음수인지를 판별하는 프로그램
		 2. 삼항연산자를 사용하여 변수방에 저장된 수가 양수면 "양수입니다."
		    그렇지 않으면 "음수 또는 0입니다."라고 출력이 되어야함
		 */
		
		int a=1;
		int b=0;
		boolean result;
		
		
Scanner scan=new Scanner(System.in);
System.out.println("값: ");
int score=scan.nextInt();
		
		String result2;
		result2=score>0 ? "양수입니다" : "음수 또는 0입니다.";
		System.out.println(result2);	
		System.out.println("-------------------");
		
		String result4;
		result4= a>1 ? "양수입니다":"음수 또는 0입니다.";
		System.out.println(result4);
		System.out.println("-------------------");
		
	}

}
