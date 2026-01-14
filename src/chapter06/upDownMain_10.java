	package chapter06;
	import java.util.Scanner;

	public class upDownMain_10 {

	    public static void main(String[] args) {
	        int select;
	        String check;

	        // 객체생성
	        UpDown updown = new UpDown();
	        Scanner scan = new Scanner(System.in);

	        System.out.println("UpDown 시작(1~100)");
	        System.out.println();

	        while(true) {
	            System.out.print("숫자 입력: ");
	            select = scan.nextInt();
	            
	            // 입력 범위 
	            if (select < 1 || select > 100) {
	                System.out.println("1~100 사이의 숫자를 입력하세요!");
	                continue;
	            }
	            
	            // 숫자 확인
	            check = updown.check(select);
	            
	            if (check.equals("정답")) {
	                System.out.println("정답입니다");
	                System.out.println(updown.getTryCount() + "회만에 정답!");
	                break;
	            } else {
	                System.out.println("→ " + check);
	                System.out.println();
	            }
	        }
	        
	        scan.close();
	        System.out.println("게임 종료!");
	    }
	}