package chapter04;
import java.util.Scanner;
public class example04 {

	public static void main(String[] args) {
		/* 학생수을 입력받아, 점수를 입력하고 점수리스트를 출력하고 
		총점과 평균을 분석하는 프로젝트*/
		
		boolean run = true;
		int studentNum =0;
		int[] score = null;
		
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("1.학생수 | 2. 점수입력 | 3. 점수리스트 | 4. 분석 | 5.종료");
			System.out.println("-------------------------------------------------");
			System.out.println("선택>");
			int selectNO=Integer.parseInt(scan.nextLine());
			
			if(selectNO == 1) {
				System.out.println("학생 수 >");
				studentNum = scan.nextInt();
				score= new int[studentNum];
				System.out.println("학생 수는"+studentNum+"명 입니다.");
			
			}else if(selectNO == 2) {
                for(int i=0; i<score.length;i++) {				
				System.out.print("score["+(i+1)+"]> ");
				score[i]=Integer.parseInt(scan.nextLine());
				}
			}else if(selectNO == 3) {
				for(int i=0; i<score.length;i++) 			
					System.out.print("score["+(i+1)+"]> "+ score[i]);
				
			}else if(selectNO == 4) {
				 int max = 0;
	                int sum = 0;
	                double avg = 0.0;

	                for(int i = 0; i < score.length; i++) {  // 세미콜론 제거
	                    max = max < score[i] ? score[i] : max;
	                    sum += score[i];
	                }
	                
	                avg = sum / (double)studentNum;
	                System.out.println("최고점수: " + max);
	                System.out.println("총점: " + sum);      // 수정
	                System.out.println("평균: " + avg);      // 수정
				
			}else if(selectNO == 5) {
				run=false;
			}else{
				System.out.println("없는 서비스 번호를 입력하셨습니다.");
		}
		}
		System.out.println("프로그램 종료");
}
}


