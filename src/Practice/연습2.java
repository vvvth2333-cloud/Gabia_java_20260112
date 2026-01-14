package Practice;

import java.util.Scanner;

public class 연습2 {

	public static void main(String[] args) {
		/*boolean과 double을 사용하여 회원 여부와 구매 금액에 따라 최종 가격을 계산하세요.
		조건:

			회원(isMember = true): 10% 할인
			비회원이지만 10만원 이상 구매: 5% 할인
			최종 금액이 5만원 미만이면 배송비 3000원 추가*/
		
		boolean isMember = true;
		boolean isnotMember = false;
		
		Scanner scan = new Scanner(System.in);
		System.out.println("회원인가요? (true/false): ");
		boolean ismember = scan.nextBoolean();
		
		System.out.println("소비금액: ");
		double price=scan.nextInt();
		int delivery = 3000;
		double sale  = 0.9;
		double sale2 = 0.05;
		
		boolean price1 = (ismember)&&(price>=100000);
		System.out.println("10% 할인으로 가격은"+(price*sale)+"입니다");
		boolean price2 = (ismember)&&(price<50000);
		System.out.println("배송비 포함으로 가격은"+(price+delivery)+"입니다");
		boolean price3 = (isnotMember)&&(price>=100000);
		System.out.println("5% 할인으로 가격은"+(price*sale2)+"입니다");
		boolean price4 = (isnotMember)&&(price<50000);
		System.out.println("10% 할인으로 가격은"+(price+delivery)+"입니다");
		
		}
		
		
				
	

}
