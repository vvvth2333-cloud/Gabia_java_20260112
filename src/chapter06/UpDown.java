package chapter06;

import java.util.Scanner;
		
	class UpDown {
	    private int answer;      // 정답 숫자
	    private int tryCount;    // 시도 횟수
	    
	    public UpDown() {
	        // 1~100 사이의 랜덤 숫자 생성
	        answer = (int)(Math.random() * 100) + 1;
	        tryCount = 0;
	    }
	    
	    // 숫자 체크 메서드
	    public String check(int num) {
	        tryCount++;
	        
	        if (num > answer) {
	            return "Down";
	        } else if (num < answer) {
	            return "Up";
	        } else {
	            return "정답";
	        }
	    }
	    
	    // 시도 횟수 반환
	    public int getTryCount() {
	        return tryCount;
	    }
	}