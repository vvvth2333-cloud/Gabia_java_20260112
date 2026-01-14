package chapter03.switchTest;

public class Switchcase06 {

	public static void main(String[] args) {
		// 9~18
		int time = (int)(Math.random()*10)+9;
		System.out.println("[현재시간: " + time +"시]");
		System.out.println("할 일: ");
		
		switch(time) {
		case 9: 
			System.out.println("프리장 흐름 보기");
			break;
		case 10:
			System.out.println("시드 충전");
			break;
		case 11:
			System.out.println("마음의 준비 하기");
			break;
		case 12:
			System.out.println("외화를 벌어오는 영웅호걸의 시간");
			break;
		case 13:
			System.out.println("1차 급등 여부 확인");
			break;
		case 14:
			System.out.println("흐름 확인");
			break;
		case 15:
			System.out.println("2차 급등여부 확인");
			break;
		case 16:
			System.out.println("흐름 확인");
			break;
		case 17:
			System.out.println("절망하기");
			break;
		case 18:
			System.out.println("앱장 준비");
			break;
		default:
			System.out.println("자기비판하기");
		}

	}//switch		
		}//main

	
	


