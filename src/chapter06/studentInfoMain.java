package chapter06;

public class studentInfoMain {

	public static void main(String[] args) {
		
		//오버로드 생성자
		StudentInfo_06 studentchoi=new StudentInfo_06(1004, "최백설", 9, "일산동구");

		//출력
	    System.out.println(studentchoi.studentID);
	    System.out.println(studentchoi.grade);
	    System.out.println(studentchoi.address);
	    System.out.println(studentchoi.getStudentName());
	    
	    //기본생성자
	    StudentInfo_06 studentKim=new StudentInfo_06;
	    studentKim.setStudentName("김군");
	    System.out.println(studentkim.getStudentName());
	    
	    studentkim.address="종로구";
	    System.out.println(studentkim.address);
	    studentchoi.address="";
	    
	    
	}
	

}
