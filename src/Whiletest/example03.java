package Whiletest;
import java.util.Scanner;
public class example03 {

	public static void main(String[] args) {
		
		boolean run=true; 
		int balance=0;
		
        Scanner scan=new Scanner(System.in);
         
         while(run) {
         System.out.println("-----------------------------");
         System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
         System.out.println("-----------------------------");
         
         System.out.print("선택> ");
         int number=Integer.parseInt(scan.nextLine());
         
        
		switch (number) {
		case 1: 
			System.out.println("예금액>");
			int money=Integer.parseInt(scan.nextLine());
			balance+=money;
			break;
		
		case 2:
			 System.out.print("출금액> ");
             int money2 = Integer.parseInt(scan.nextLine());
             balance=-money2;
             break;
			
		case 3:
			System.out.println("잔고> ");
			System.out.println(balance);
			break;
			
		case 4:
			run=false;
			System.out.println("종료");
			break;
			
		default:
			System.out.println("번호를 다시 입력하세요");
		
	}
	}
	
	}
	}
