package ForTest;

public class For08 {

	public static void main(String[] args) {
		
    for(int i=2;i<=9;i++) {
    	System.out.println("[ "+i+" 단] "+"\t");
    }
    	System.out.println();
    	for(int i=1;i<=9;i++) {
    		for(int j=2;j<=9;j++) {
    			System.out.print(j+"X"+i+"="+(j*i)+"\t");
    		}
    		System.out.println("");
    		
    }//out for
    	
	}//main

}//class
