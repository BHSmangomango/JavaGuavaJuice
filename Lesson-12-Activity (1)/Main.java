class Main {

  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  string CreditCardType(String card_number){
    if(card_number.substring(0,1).equals(4))
      return "visa";
    else if(card_number.substring(0,2).equals(34)||card_number.substring(0,2).equals(37))
      return "America Express";
    else if(card_number.substring(0,2).equals(36))
      return "Diner Club";
    else if(card_number.substring(0,2).equals(51)||card_number.substring(0,2).equals(55))
      return "Mastercard";
    else if(card_number.substring(0,4).equals(6011)||card_number.substring(0,2).equals(65))
      return "Discovery";
  }


  void init(){
   
  }

  
  
}