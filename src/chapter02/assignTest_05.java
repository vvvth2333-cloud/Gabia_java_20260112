package chapter02;

public class assignTest_05 {

	public static void main(String[] args) {
		//전위연산
		System.out.println("===전위연산===");
		int gameScore=150;
		
		// ++gameScore => gameScore=gameScore+1;
		int lastScore= ++gameScore;
		System.out.println(gameScore); //151
		System.out.println(lastScore); //151
		System.out.println("-----------------");
		
		//#1 --gameScore => gameScore=gameScore-1;
		int lastScore2 = --gameScore;
		System.out.println(gameScore); //150
		System.out.println(lastScore2); //150
		System.out.println("------------------");
		
		//후위연산
		System.out.println("===후위연산===");
		
		// ++gameScore => gameScore=gameScore+1;
		int lastScore3= gameScore++;
		System.out.println(lastScore3); //150
		System.out.println(gameScore); //151
		System.out.println("-----------------");
		
		//#1 --gameScore => gameScore=gameScore-1;
		int lastScore4 = gameScore--;
		System.out.println(lastScore4); //151
		System.out.println(gameScore); //150
		System.out.println("------------------");

	}

}
