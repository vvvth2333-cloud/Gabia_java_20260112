package example;

import java.util.Scanner;

public class example13 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 나이와 인원수를 입력받으세요.
		 * 2. 기본 입장료는 1인당 20,000원입니다.
		 * 3. 나이에 따른 할인율을 적용하세요.
		 *    - 7세 미만: 무료 (0원)
		 *    - 13세 미만: 50% 할인
		 *    - 65세 이상: 30% 할인
		 *    - 그 외: 정상가
		 * 4. 총 입장료를 계산하세요.
		 * 5. 5명 이상이면 단체 할인 10%를 추가로 적용하세요.
		 * 6. 삼항연산자를 활용하여 할인 적용 여부를 출력하세요.
		 */
		
		Scanner scan=new Scanner(System.in);
		System.out.println("나이: ");
		int age=scan.nextInt();
		System.out.println("인원: ");
		int people=scan.nextInt();

		int baseprice=20000;
	    int price; //1인당 가격
	    
	    //나이별 할인(중첩 삼항연산)
	    price= age < 7 ? 0:
	    	   age < 13? baseprice/2:
	    	   age >= 65? (baseprice*70)/100: baseprice; //7,13,65다 해당이 안되면 baseprice로 한다.
	    	   
	    // 총 입장료
	    int totalprice = price*people;
	    
	    // 단체할인 여부
	    boolean isGroupDiscount = people >= 5;
	    
	    // 단체할인 적용
	    int finalprice= isGroupDiscount ? (totalprice*90)/100:totalprice; 
	    
	    //할인정보 확인
	    String ageDiscount= age<7 ?"무료":
	    	                age<13?"50%할인":
                            age>=65?"30%할인"	:
                            "정상가";
                           
        String groupInfo = isGroupDiscount ? "(단체할인 10% 추가적용)" : "";
        
        System.out.println("==========================================");
        System.out.println("연령 할인: " + ageDiscount);
        System.out.println("1인 가격: " + price + "원");
        System.out.println("인원: " + people + "명");
        System.out.println("단체 할인 전: " + totalprice + "원");
        System.out.println("최종 금액: " + finalprice + "원 " + groupInfo);
        System.out.println("==========================================");
		
	}

}
