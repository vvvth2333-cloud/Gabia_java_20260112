package chapter05;

public class Example02 {
    
    // 멤버 변수
    int num1 = 10;
    int num2 = 20;
    
    // static 메서드 - 반환값 있음
    public static int sum(int a, int b) {
        int hap = a + b;
        return hap;
    }
    
    // static 메서드 - 반환값 없음
    public static void total(int a, int b) {
        System.out.println("void 메소드 출력: " + (a + b));
    }
    
    // 인스턴스 메서드
    public int result(int num1, int num2) {
        int result = num1 + num2;
        return result;
    }
    
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        
        // 반환값 있음 (static 메서드)
        int result = sum(num1, num2);
        System.out.println("반환값 출력: " + result);
        
        // 인스턴스 메서드 호출
        Example02 result1 = new Example02();
        int area = result1.result(10, 20);
        System.out.println("값: " + area);
        
        // 반환값 없음 (void 메서드)
        total(num1, num2);
    	

		
	}
	}


