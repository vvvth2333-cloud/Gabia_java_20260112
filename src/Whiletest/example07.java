package Whiletest;
import java.util.Scanner;
public class example07 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu;
		int totalPrice = 0;
		int Price = 5000;
		
		while(run) {
		System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║            스마트 카페 주문 시스템           ║");
        System.out.println("╚═════════════════════════════════════════╝\n");
		System.out.println("1. 커피주문 | 2. 디저트 주문 | 3.영수증 출력 | 4.종료");
		System.out.println("----------------------------------------------");
		System.out.println("선택>>");
		
		choice = Integer.parseInt(scan.nextLine());
		
		if(choice ==1 ) {
			System.out.println("주문수량:");
			count = Integer.parseInt(scan.nextLine());
			System.out.println("온도 선택: (1. HOT / 2. ICE): ");
			temperature = Integer.parseInt(scan.nextLine());
			System.out.println("사이즈: (1. Regular / 2. Large): ");
			size = Integer.parseInt(scan.nextLine());
			
			System.out.println("--커피 주문 내역--");
			 String temp = "";
			    if(temperature == 1) { //if로 온도판단
			        temp = "HOT";
			    } else if(temperature == 2) {
			        temp = "ICE";
			    }
			    
			    String sizeStr = "";
			    int price = 0;
			    if(size == 1) {
			        sizeStr = "Regular";
			        price = 4000;
			    } else if(size == 2) {
			        sizeStr = "Large";
			        price = 5000;
			    }
			    
			    for(int i = 1; i <= count; i++) {
			        System.out.println(i + ". " + temp + " 아메리카노 (" + sizeStr + ") - " + price + "원");
			    }
			    
			    int total = price * count;
			    System.out.println("총 금액: " + total + "원");
			    
			    
				    
			}
			
			
		}
		System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║            📜 영 수 증 📜                ║");
        System.out.println("╠═════════════════════════════════════════╣");
        System.out.println("║  스마트 카페에서 구매해주셔서                 ║");
        System.out.println("║  감사합니다!                              ║");
        System.out.println("╚═════════════════════════════════════════╝\n");

	}

}

