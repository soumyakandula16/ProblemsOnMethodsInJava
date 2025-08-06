package objects;
import java.util.*;
public class Doctors {
	String name;
	String profession;
    public Doctors(String name,String profession) {
    	this.name=name;
    	this.profession=profession;
    }
    public void getDoctorDetails() {
    	System.out.println("Doctor name is :"+name+" profession is :"+profession);
    }
    public int calculateBMI(int wt,int ht) {
    	return wt/(ht*ht);
    }
    public  void printHealthStatus(int bmi) {
        if (bmi < 18) {
            System.out.println("Health Status: Underweight");
        } else if (bmi < 25) {
            System.out.println("Health Status: Normal weight");
        } else if (bmi < 30) {
            System.out.println("Health Status: Overweight");
        } else {
            System.out.println("Health Status: Obese");
        }
    }
    public String admissionStatus(String s1,String s2) {
    	if(s1.equals("cough") && s2.equals("fever")) {
    		return "need to admit in hospital";
    	}
    	return "no need to admit";
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
          Doctors d1=new Doctors("soumya","cardiologist");
          d1.getDoctorDetails();
          System.out.println("BMI value is "+d1.calculateBMI(70,2));
          d1.printHealthStatus(20);
          System.out.println(d1.admissionStatus("cough","fever"));
          
          
	}

}
