class Main {

	public static void main(String[] args) {
    	(new Main()).init();
	}

	void printFunction(String test){
		System.out.println(test);
	}

	double FtoC(double F){
		double conversion = (F-32.0)*(5.0/9.0);
		return conversion;
	}

	double sphereVolume(double r){
		double conversion = (4.0/3.0)*(Math.PI)*r*r*r;
		return conversion;
	}



  void init(){
	printFunction("hello");
	FtoC(32);
	sphereVolume(32);

  }

  
 
}