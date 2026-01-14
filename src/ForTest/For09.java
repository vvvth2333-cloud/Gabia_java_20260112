package ForTest;

public class For09 {

	public static void main(String[] args) {
		System.out.println("==연필==");
		for(int i=500;i<=500;i++) {
			for(int j=1;j<6;j++) {
				System.out.println("연필"+j+"개"+"="+(i*j)+"원");
				
		} //int for
			System.out.println("==공책==");
			for(int z=1000;z<=1000;z++) { // a*b 일때 z=a
				for(int c=1;c<6;c++) {//a*b 일때 b=c
					System.out.println("공책"+c+"개"+"="+(z*c)+"원");
					
				} //int for
				System.out.println("==지우개==");
				
				for(int k=300;k<=300;k++) {
					for(int p=1;p<6;p++) {
						System.out.println("지우개"+p+"개"+"="+(k*p)+"원");
						
					} //int for
					System.out.println("=============================");
	}//out for
		
	}//main

		} //+2
		}
}

/*String name ="";
  int price = 0;
  if (item==1) {
      name = "연필";
      price=500;
      }else if (item ==2) {
      name="공책";
      price = 1000;
      }else{
       name="지우개";
       price=300;
       }
       system.out.println("==="+name+"===");
       */
