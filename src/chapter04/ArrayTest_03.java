package chapter04;

public class ArrayTest_03 {

	public static void main(String[] args) {
		
		double[] data = new double[5];
		int size=0;
		
		data[0]=10.0;
		size++; //size=size+1; -> 1
		data[1]=20.0;
		size++; //size=size+1; -> 2
		data[2]=30.0;
		size++; //size=size+1; -> 3
		
		double total=1.0;
		
		System.out.println(size);
		//System.out.println(data[3]);
		//System.out.println(data[4]);
		
		for(int i=0;i<size;i++) {
			System.out.println(data[i]);
			total*=data[i];
		}//for
		
		System.out.println("Total:= "+total);

	}

}
