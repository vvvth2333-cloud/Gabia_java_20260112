package ForTest;
import java.util.Scanner;
public class for03 {

	public static void main(String[] args) {
		// 입력받은 수를 초과하면 반복문을 멈추는 조건
		int i, sum=0;
		
		Scanner scan = new Scanner(System.in);
		System.out.print("정수를 입력하세요:");
		int num=scan.nextInt();
		
		for(i=1;;i++) {
			if(sum>num) {
				break;
		}//if
			
		  sum+=1;//sum=sum+i
		  System.out.println(i+"");
		}//for
		
		System.out.println();
		System.out.println(i+"까지의 총합:"+sum);
	}

}
