package chapter02;

public class arithTest_02 {

	public static void main(String[] args) {
		// +,-,*,/,%
		
		int a1=5;
		int a2=2;
		
		int result1=a1+a2;
		System.out.println("덧셈: "+result1);
		
		int result2=a1-a2;
		System.out.println("뺄셈: "+result2);

		double result3=(double)a1/a2;
		System.out.println("나누기: "+result3); //double-> 점수같이 나머지가 없는 것
		
		int result4=a1*a2;
		System.out.println("곱하기: "+result4);
		
		int result5=a1%a2;
		System.out.println("나머지: "+result5);


	}

}
