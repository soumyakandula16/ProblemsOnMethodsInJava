package objects;

public class Products {
    String name;
      int  price;
    String category;
    public Products(String name,int val,String category) {
    	this.name=name;
        price=val;
    	this.category=category;
    	
    }
    public void getProductDetails() {
    	System.out.println("Product name is :"+name+" price "+price+" category is :"+category);
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Products p1=new Products("bottle",50,"plastic");
		p1.getProductDetails();

	}

}
