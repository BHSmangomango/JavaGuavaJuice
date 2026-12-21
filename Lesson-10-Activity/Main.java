
class Main {
	public static void main(String[] args) {
    	(new Main()).init();
	}

	double GPA(double gpa){
			if(gpa > 90)
				return gpa*1.1;
			else
				return gpa;
		}
	string isGraduating(double gradelevel, double credits){
		if(gradelevel == 12 && credits >= 44)
			return "Student is Graduating";
		else
			return "Student is NOT Graduating";
	}


	void init(){
		System.out.println(isGraduating(12,44));
  }

 
  
}