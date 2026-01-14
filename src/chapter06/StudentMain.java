package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		
        //기본생성자를 이용한 student1 객체 생성
		Student_07 student1 = new Student_07();
		//이름 주소 입력하고 출력
		    student1.studentName="솔자바";
		    student1.address="종로구";
		    student1.showStudentInfo();
		    
		    System.out.println();
		    // 생성자를 이용한 이름 주소 초기화 student2
		    public Student_07() student2 = new Student_07("솔데이터", "강남구");
		    //출력
		    student2.showStudentInfo();
		    System.out.println();
	}
		    
		    //getter/setter 초기화 student3
	        Student_07 student2 = new student2;
		    }
		    
		    // 매개변수가 있는 생성자 (이름, 주소)
		    public Student_07(String studentName, String address) {
		        this.studentName = studentName;
		        this.address = address;
		    }
		    
		    // getter 메서드
		    public String getStudentName() {
		        return studentName;
		    }
		    
		    public String getAddress() {
		        return address;
		    }
		    
		    // setter 메서드
		    public void setStudentName(String studentName) {
		        this.studentName = studentName;
		    }
		    
		    public void setAddress(String address) {
		        this.address = address;
		    }
		    
		    // 학생 정보 출력 메서드
		    public void showStudentInfo() {
		        System.out.println("학생 이름: " + studentName);
		        System.out.println("주소: " + address);
		    }
		}

		// 메인 클래스
		class Main {
		    public static void main(String[] args) {
		        // 1. 기본 생성자를 이용한 student1 객체 생성
		        Student_07 student1 = new Student_07();
		        student1.showStudentInfo();
		        System.out.println();
		        
		        // 2. 이름만 있는 생성자를 이용한 studentname 객체 생성
		        Student_07 studentname = new Student_07("김철수");
		        studentname.showStudentInfo();
		        System.out.println();
		        
		        // 3. 생성자를 이용한 이름, 주소 초기화 student2
		        Student_07 student2 = new Student_07("이영희", "서울시 강남구");
		        student2.showStudentInfo();
		        System.out.println();
		        
		        // 4. getter/setter를 이용한 초기화 student3
		        Student_07 student3 = new Student_07();
		        student3.setStudentName("박민수");
		        student3.setAddress("부산시 해운대구");
		        student3.showStudentInfo();
		    }
		}
	}
}


