package chapter04;

public class ArrayTest_06 {

	public static void main(String[] args) {
		/*
		 * for이용 score점수 출력 => 
		score[0]: 98 sum변수방에 점수 누적 avg변수방 선언후 평균 출력(단 실수타입)
		 */
		
		    int[] score = {98, 85, 92, 78, 88, 95};
		    
		    System.out.println("===score 출력===");
		    
		    // sum 변수 선언
		    int sum = 0;
		    
		    // for문으로 점수 출력 및 합계 계산
		    for(int i=0; i<score.length; i++) {
		        System.out.println("score["+i+"]: "+score[i]);
		        sum += score[i];  // sum 변수에 점수 누적
		    }
		    
		    // avg 변수 선언 (실수 타입)
		    double avg = (double)sum / score.length;
		    
		    // 결과 출력
		    System.out.println("\n총점(sum): " + sum);
		    System.out.println("평균(avg): " + Math.round(avg));
		}

	}




