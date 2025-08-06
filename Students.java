package objects;

public class Students {
	String name;
	int id;
	String branch;
	
	Students(String name,int id,String branch){
		this.name=name;
		this.id=id;
		this.branch=branch;
	}
	public void studentDetails() {
		System.out.println("Name of Student is "+name+" id is "+id+" branch is "+branch);
	}
	public int studentMarks(int Maths,int science,int social) {
		return Maths+science+social;
	}
	public char getGrade(int p) {
		if(p>=90) {
			return 'a';
		}
		else if(p<90 && p>=70) {
			return 'b';
		}
		else if(p<70 && p>=50) {
			return 'c';
		}
		else if(p<50 && p>30) {
			return 'd';
		}
		else if(p>24) {
			return 'p';
		}
		else {
			return 'f';		}
	}
	public boolean isEligible(int val) {
		if(val>80) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s1=new Students("soumya",16,"cse");
          s1.studentDetails();
          System.out.println("student total marks is :"+s1.studentMarks(100,80,30));
          System.out.println("grad is :"+s1.getGrade(89));
          if(s1.isEligible(89)) {
        	  System.out.println("she is eligible for scholorship");
          }
          else {
        	  System.out.println("not eligible");
          }
          
          
	}

}
