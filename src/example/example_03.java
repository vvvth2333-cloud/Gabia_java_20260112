package example;

import java.util.Scanner;

public class example_03 {

	public static void main(String[] args) {
		// #1
		// 삼항연산자를 이용하여 score이 60 보다 크거나 같으면 합격
		// 그렇지 않으면 불합격으로 반환 하시오.
		// 조건?합격:불합격
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("score: ");
		int score=scan.nextInt();
		
		String result1;
		result1= score>=60 ? "합격" : "불합격";
		System.out.println(result1);	
		System.out.println("-------------------");
		
		// #2
		// 삼항연산자를 이용하여 score2가 90보다 크면 'A'이고
		// score2가 80보다 크면 'B' 그 이하는 모두 'C'로 간주한다.
		
        
		System.out.println("score2: ");
		int score2=scan.nextInt();
		
		String result2;
		result2= score2>90 ? "A" : "B";
		result2= score2>80 ? "B" : "C";
		System.out.println(result2);
		System.out.println("------------------");
		
	}

}