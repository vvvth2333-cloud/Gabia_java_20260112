package chapter06;

public class StudentInfo_06 {

	int studentID;
	private String studentName;
	int grade;
	String address;
	
	//생성자
	
	//생성자 오버로딩(studentID,studentName,grade,address)
	
	public StudentInfo_06(int studentID, String studentName, int grade, String address) {
		super();
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.address = address;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
}