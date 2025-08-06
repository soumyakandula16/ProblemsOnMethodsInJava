package objects;
import java.util.*;
public class Car {
	String brand;
	int model;
	int price;
	public Car(String brand,int model,int price) {
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	public void getDetails() {
		System.out.println("brand is "+brand+" model is "+model+" price is :"+price);
	}
	public int calMileage(int fuel,int km) {
		return km/fuel;
	}
	public String maitenance(int val) {
		if(val>5000) {
			return "its require maitenance";
		}
		return "no need maintenance";
	}
	public int getResaleValue(int price, int depreciation) {
        if (depreciation > price) {
            System.out.println("Depreciation exceeds price. Returning 0.");
            return 0;
        }
        return price - depreciation;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         Car c1=new Car("suzuki",2025,25000);
         c1.getDetails();
         System.out.println("mileage is "+c1.calMileage(3,100));
         System.out.println(c1.maitenance(5500));
         System.out.println(c1.getResaleValue(255000,10000));
         
	}

}
