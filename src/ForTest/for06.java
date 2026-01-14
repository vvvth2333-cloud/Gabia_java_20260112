package ForTest;

public class for06 {

	public static void main(String[] args) {
		// 1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하시오.
		
		int num;
		int total = 0;
		
		for(num=1;num<100;num++) {
			if(num%3 != 0 ) {
				continue;
}
			
			System.out.print(num+" ");
			total+=num;
		}//for
		
		System.out.println();
		System.out.println("1부터 100까지의 수 중 3의 배수의 합: " + total);

		System.out.println("---------------------------------");
	}
}

