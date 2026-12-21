class Main {

  public static void main(String[] args) {
    (new Main()).init();
  }
  
  void print(Object o){System.out.println(o);}
  void printt(Object o){System.out.print(o);}

  void init(){
    
  }



  
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

  int allowance(){
    int pennies = 1;
    int days = 1;
    while(!(pennies >= 500)){
      pennies = pennies * 2;
      day++;
    }
  }

  int addTwoNumbers(){
    int random1 = randInt();
    int random2 = randInt();
    int user = Input.readInt();
    int random_total = random1 + random2;
    while(user != random_total){
      System.out.println("wrong, try again!");
    else
      System.out.printIn("congrats, you got it right!");

    }
  }

}