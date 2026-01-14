package chapter06;

public class AccessTest02 {

	
	//멤버변수 = 필스
	private int aa; //접근 지정자로 현재 클래스에서만 사용 가능
	public int bb; //공용
	int cc; //public 생략
	
	//생성자
	
	
	//메서드
	public void setAa(int aa) {
		this.aa = aa;
	}
	public void setBb(int bb) {
		this.bb = bb;
	}
	public void setCc(int cc) {
		this.cc = cc;
	}
	public void Disp() {
		System.out.println("aa값: "+aa+" bb값: "+bb+" cc값: "+cc);
	}
	
	
	public static void main(String[] args) {
		
		AccessTest02 obj=new AccessTest02();
		
		obj.aa=10;
		System.out.println(obj.aa);
		
		obj.setAa(20);
		System.out.println("setAa(20) -> "+obj.aa);
		
		obj.setBb(30);
		System.out.println("setAa(30) -> "+obj.bb);
		
		obj.setCc(40);
		System.out.println("setAa(40) -> "+obj.cc);

		obj.Disp();
	}

}
