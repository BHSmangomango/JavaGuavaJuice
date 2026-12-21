class Main {

  public static void main(String[] args) {
    (new Main()).init();
  }

  }

   String EncryptThree(String txt){
    String bld="";
    for (int x = 0; x < txt.length(); x++){
      char ch = txt.charAt(x);

      if(ch == "A" || ch == "a"){
        bld+="·−";
      }
      else if(ch == "B" || ch == "b"){
        bld+="−···";
      }
      else if(ch == "C" || ch == "c"){
        bld+="−···";
      }
      else if(ch == "D" || ch == "d"){
        bld+="−·−·";
      }
      else if(ch == "E" || ch == "e"){
        bld+="−··";
      }
      else if(ch == "F" || ch == "f"){
        bld+="·";
      }
      else if(ch == "G" || ch == "g"){
        bld+="··−·";
      }
      else if(ch == "H" || ch == "h"){
        bld+="−−·";
      }
      else if(ch == "I" || ch == "i"){
        bld+="····";
      }
      else if(ch == "J" || ch == "j"){
        bld+="··";
      }
      else if(ch == "K" || ch == "k"){
        bld+="·−−−";
      }
      else if(ch == "L" || ch == "l"){
        bld+="−·−";
      }
      else if(ch == "M" || ch == "m"){
        bld+="·−··";
      }
      else if(ch == "N" || ch == "n"){
        bld+="−·";
      }
      else if(ch == "O" || ch == "o"){
        bld+="−−−";
      }
      else if(ch == "P" || ch == "p"){
        bld+="·−−·";
      }
      else if(ch == "Q" || ch == "q"){
        bld+="−−·−";
      }
      else if(ch == "R" || ch == "r"){
        bld+=".-.";
      }
      else if(ch == "S" || ch == "s"){
        bld+="...";
      }
      else if(ch == "T" || ch == "t"){
        bld+="-";
      }
      else if(ch == "U" || ch == "u"){
        bld+="..-";
      }
      else if(ch == "V" || ch == "v"){
        bld+="...-";
      }
      else if(ch == "W" || ch == "w"){
        bld+=".--";
      }
      else if(ch == "X" || ch == "x"){
        bld+="-..-";
      }
      else if(ch == "Y" || ch == "y"){
        bld+="-.--";
      }
      else if(ch == "Z" || ch == "z"){
        bld+="--..";
      }
      else if(ch == ' '){
        bld+=' ';
      }
    }
    return bld;
  }


    void init(){
      string msg = EncryptThree("hello world");
      System.out.printLn(EncryptThree(msg));
    }
