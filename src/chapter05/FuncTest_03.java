package chapter05;

import javax.swing.JOptionPane;

public class FuncTest_03 {
    public static void Display1(String[] A) {
		
    	String res="";
    	// A 배열 변수방의 요소를 모두 res에 저장하는 method
    	for(int i=0;i<A.length;i++) {
    		res += A[i]+" ";
	}
    	System.out.println(res);
    	JOptionPane.showMessageDialog(null, "배열의 요소/n"+res);
    }//Dispaly1
    
	public static void main(String[] args) {
		
		
		String str[] = { "Java", "Oracle", "JSP", "HTML5", "CSS", "SpringBoot"};
		
		Display1(str);
		
		System.out.println();
		
		

	}

}
