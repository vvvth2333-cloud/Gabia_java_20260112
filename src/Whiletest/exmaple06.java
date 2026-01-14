package Whiletest;
import java.util.Scanner;
public class exmaple06 {

	public static void main(String[] args) {
		
		int cnt, num;
		int i, sum=0;
		boolean run = true;
		String str = ""; 
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=Integer.parseInt(scan.nextLine()); 
			
			switch (num) {
			case 1: 
				System.out.print("빵 개수 입력: ");
				num= Integer.parseInt(scan.nextLine());
				for(i=1;;i++) {
					if(sum>num) {
						
					}
						sum+=1;
						  System.out.println(num+"");
						  break;
						}
						
						System.out.println();
						System.out.println("빵"+num+"개가 완성되었습니다.");
						break;
						
			case 2:
				System.out.print("빵 개수 입력: ");
				num= Integer.parseInt(scan.nextLine());
				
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
			
		
	


	

	

	


