package chapter06;

public class Product {

	 String name;
	    int price;
	    float discountRate;
	    
	    public Product() {
			
		}
	    

	    	
	    	public Product(String name, int price) {
		        this.name = name;
		}
	    	public Product(String name, int price, float discountRate) {
		        this.name = name;
	    	}
	    	
	    	public void showInfo() {
	    		System.out.println(
	    				"상품명: " + name +"| 원가: "+price +""+"|할인율:"+discountRate+""
	    				 +"|할인율 " + discountRate + " " + "| 할인된 가격: " + getDiscountPrice());
	    	
	    	
	    	}

			private String getDiscountPrice() {
				// TODO Auto-generated method stub
				return null;
			}
}
