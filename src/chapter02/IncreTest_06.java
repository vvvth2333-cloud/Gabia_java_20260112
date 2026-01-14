package chapter02;

public class IncreTest_06 {

	public static void main(String[] args) {
		
		int a, b, c; //초기화는 되지 않음
		a=10;
		b=20;
		c=3;

		//전위연산 a=a+1 => ++a, a+=1
		System.out.println("++a: "+ (++a));
		
		//후위연산
        System.out.println("a++: "+ (a++));
        System.out.println("후위연산: "+a);
        System.out.println("----------------");
        
        System.out.println("c++: "+ (c++));
        System.out.println("후위연산: "+c);
        System.out.println("----------------");
        
        System.out.println("++a + b++: " + (++a + b++));
        System.out.println("후위연산: "+ b);
        System.out.println("-------------------------");
        
        System.out.println("++a: "+ (++a));
        System.out.println("b++: "+ (b++));
        System.out.println("후위연산"+ b);
        System.out.println("++a + b++: " + (++a + ++b));
        System.out.println("후위연산: "+ b);
        
 }

}
