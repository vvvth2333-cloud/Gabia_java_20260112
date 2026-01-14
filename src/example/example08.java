package example;

public class example08 {

	public static void main(String[] args) {
		/*
		 * 1. 피자는 총 5판이 있고, 한 판당 8조각입니다.
		 * 2. 친구는 12명입니다.
		 * 3. 친구 한 명당 먹을 수 있는 피자 조각 수를 계산하세요.
		 * 4. 남는 피자 조각 수를 계산하세요.
		 * 5. 결과를 출력하세요.
		 */
		
		int a1=5;
		int a2=8;
		int a3=12;
		
		int result=a1*a2;
		
		int result2=(int)result/a3;
		System.out.println("인당 지급: "+result2);
		
		int result3=result%a3;
		System.out.println("남은 조각: "+result3);
		
		
	}

}
