package chapter06;

public class TakeTrans {

	public static void main(String[] args) {
		// 학생 2명 생성
		StdInfo studentJames = new StdInfo("James", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);

		//studentJames가 bus100번 버스 타기
		 Bus bus100 = new Bus(100);
	        studentJames.takeBus(bus100);
		//학생 잔액 확인
	        studentJames.showInfo();
		//버스 수입
	        bus100.showinfo();
		System.out.println("-----------------------------");
		
		// studentTom과 bus999번 버스 타기
		Bus bus999 = new Bus(999); 
        studentTom.takeBus(bus999);
		//학생잔액 확인
        studentTom.showInfo();
		//버스 수입
        bus999.showinfo();
        
        System.out.println("----------------------------");
        Subway subwaygreen = new Subway("2호선");
	        studentTom.takeSubway(subwaygreen);
		//정보 확인
	        studentTom.showInfo();
	        subwaygreen.showinfo();
	        studentJames.takeSubway(subwaygreen);
	        
		//정보 확인
	        studentJames.showInfo();
        System.out.println("----------------------------");
        Subway subwayOrange = new Subway("3호선");
        
	}

}
