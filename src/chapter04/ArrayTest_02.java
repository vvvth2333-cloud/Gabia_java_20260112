package chapter04;

public class ArrayTest_02 {

	public static void main(String[] args) {
		
		double[] data = new double[5];
		
		data[0]=10.0;
		data[1]=10.0;
		data[2]=10.0;
		
		double total=1.0;
		
		for(int i=0;i<data.length;i++) {
			System.out.println(data[i]);
			total*=data[i];
		}//for
		
		System.out.println("Total: "+total);

	}

}
