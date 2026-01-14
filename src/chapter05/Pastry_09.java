package chapter05;

import java.util.Scanner;

public class Pastry_09 {

	//멤버변수
	
	
	   /*public Pastry_09() {*/
		
	
	//메서드
	public void makeBread() {
    	System.out.println("빵을 만듭니다");
	}
	//overload
	public void makeBread(int cnt, String name) {
		
		
		for(int i=0;i<cnt;i++) {
			System.out.println((i+1)+"번째"+name+" 빵을 만들었습니다.");
				
		System.out.println("요청하신" +cnt+ "개의"+name+" 빵을 모두 완료 했습니다.");
		}
		}
		
		void order( ) {
			
			Scanner scan= new Scanner(System.in);
			boolean run =true;
		
			
			while(run) {
				System.out.println("------------------------------------------");
				System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
				System.out.println("------------------------------------------");
				System.out.print("선택>>");
				
				int num=Integer.parseInt(scan.nextLine()); 
				
				switch (num) {
				case 1: 
					System.out.print("빵 개수 입력: ");
					int cnt1= Integer.parseInt(scan.nextLine());
					makeBread(cnt1,"기본");
					break;
				case 2:
					System.out.print("빵 개수 입력: ");
					int cnt2 = Integer.parseInt(scan.nextLine());
					System.out.println("------------------------------------------");
					System.out.println("크림 | 단팥");
					System.out.println("------------------------------------------");
					System.out.print("선택>>");
					String breadType = scan.nextLine();
					
					switch (breadType) {
					case "1":
					case "크림":
						 System.out.println("크림빵"+num+"개가 완성되었습니다.");
						 break;
						
					case "2":
					case "단팥":
						System.out.println("단팥빵"+num+"개가 완성되었습니다.");
						System.out.println();
					}
						break;
					   
						
			    case 3:
			    	    run=false;
						System.out.println("종료 되었습니다.");
						break;
		}
}
		}
}