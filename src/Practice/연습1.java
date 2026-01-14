package Practice;

import javax.swing.JOptionPane;

public class 연습1 {

	public static void main(String[] args) {

/*double 타입과 if문을 사용하여 섭씨를 화씨로 변환하고, 
 * 온도에 따라 날씨 상태를 출력하는 프로그램을 작성하세요.
화씨 = (섭씨 × 9/5) + 32
0도 미만: "영하입니다"
0~15도: "춥습니다"
16~25도: "쾌적합니다"
26도 이상: "덥습니다"*/
		
		int celsius;
		celsius=Integer.parseInt(JOptionPane.showInputDialog("온도를 입력하세요:"));
        if(celsius<0) {
        	System.out.println("영하입니다.");
        }else if(celsius<=15){
        	System.out.println("춥습니다.");
        }else if(celsius<=25){
        	System.out.println("쾌적합니다.");
        }else{
        	System.out.println("덥습니다.");
        }
        }
	}


