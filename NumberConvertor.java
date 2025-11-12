import java.util.Scanner; 
class NumberConvertor{
 public static void main(String args[]){
   Scanner input = new Scanner(System.in);
   boolean running=true;
   
//Figure 1 – icalc Number Converter Home Page   
   System.out.println("                                    __  ______             __                       ");   
   System.out.println("                                   |  \\/      \\           |  \\                   ");
   System.out.println("                                    \\$$| $$$$$$\\   _____  | $$  _______           ");
   System.out.println("                                   |  \\| $$   \\$$ |     \\ | $$ /       \\        ");
   System.out.println("                                   | $$| $$        \\$$$$$\\| $$|  $$$$$$$          ");      
   System.out.println("                                   | $$| $$   __  /     $$| $$| $$                  ");
   System.out.println("                                   | $$| $$__/  \\| $$$$$$$| $$| $$_____            ");
   System.out.println("                                   | $$ \\$$    $$\\$$    $$| $$ \\$$     \\        ");
   System.out.println("                                    \\$$  \\$$$$$$  \\$$$$$$$ \\$$  \\$$$$$$$       ");         
   System.out.println("       "); 
   System.out.println(" _   _                       _                        _____                                          _                          "); 
   System.out.println("| \\ | |                     | |                      / ____|                                        | |                        "); 
   System.out.println("|  \\| |  _   _   _ __ ___   | |__     ___   _ __     | |        ___    _ __   __   __   ___   _ __  | |_    ___   _ __              "); 
   System.out.println("| . ` | | | | | | '_ ` _ \\  | '_ \\   / _ \\ | '__|    | |       / _ \\  | '_ \\  \\ \\ / /  / _ \\ | '__| | __|  / _ \\ | '__|      "); 
   System.out.println("| |\\  | | |_| | | | | | | | | |_) | |  __/ | |       | |____  | (_) | | | | |  \\ v /  |  __/ | |    | |_  |  __/ | |                 "); 
   System.out.println("|_| \\_|  \\__,_| |_| |_| |_| |_.__/   \\___| |_|        \\_____|  \\___/  |_| |_|   \\_/    \\___| |_|     \\__|  \\___| |_|                "); 
   System.out.println(" "); 
   System.out.println("===================================================================================================================================       "); 
   System.out.println(" "); 
//
  while(running){
   System.out.println("    [01] Decimal Converter   "); 
   System.out.println("    [02] Binary Converter       ");
   System.out.println("    [03] Octal Converter       "); 
   System.out.println("    [04] Hexadecimal Converter       "); 
   System.out.println("    [05] Roman Number Converter      "); 
   System.out.println("  "); 
   
   System.out.print("Enter Option->" ); 
   int option=input.nextInt();
   
   switch(option){
	   case 1:
	    DecimalConverter(input);
	    break;
	   case 2:
	    BinaryConverter(input);
	    break;
	   case 3:
	    OctalConverter(input);
	    break;
	   case 4:
	    HexadecimalConverter(input);
	    break;
	   case 5:
	    RomanNumberConverter(input);
	    break;
	   default:
	    System.out.println("Invalid Option");
   }
   System.out.print("Do you want to go to homepage (Y/N) ->" ); 
   String choice=input.next();    
   if(!choice.equalsIgnoreCase("Y")){
       running = false;
    }
   }
   input.close();

}
//Decimal Converter

  public static void DecimalConverter(Scanner input){  
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                       Decimal Converter                            |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 
  
   System.out.print("Enter an Decimal number:" ); 
   int decimal=input.nextInt(); 
   System.out.println("  ");    

  if(decimal>=0){
   String binary=Integer.toBinaryString(decimal);   
   System.out.println("   Binary number:"+binary); 

   String Octal=Integer.toOctalString(decimal);   
   System.out.println("   Octal number:"+ Octal); 

   String hexa=Integer.toHexString(decimal);   
   System.out.println("   Hexadecimal number:"+ hexa.toUpperCase()); 
   System.out.println("  "); 
   
 }else{
   System.out.println("   Invalid input..." ); 
   System.out.println("  "); 
     
	   }  
  }   
//Binary Converter
  public static void BinaryConverter(Scanner input){  
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                       Binary Converter                             |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 
  
   System.out.print("Enter an Binary number:" ); 
   String Binary=input.next();  
   System.out.println("  ");    

  if(Binary.matches("[01]+")){
   int decimal=Integer.parseInt(Binary,2);   
   System.out.println("   Decimal number:"+decimal); 

   String Octal=Integer.toOctalString(decimal);   
   System.out.println("   Octal number:"+ Octal); 

   String hexa=Integer.toHexString(decimal);   
   System.out.println("   Hexadecimal number:"+ hexa.toUpperCase()); 
   System.out.println("  "); 
    
 }else{
   System.out.println("   Invalid input..." ); 
   System.out.println("  "); 
  
	   }      
  }
//Octal Converter  

  public static void OctalConverter(Scanner input){  
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                       Octal Converter                              |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 
  
   System.out.print("Enter an Octal number:" ); 
   String Octal=input.next();  
   System.out.println("  ");    

  if(Octal.matches("[0-7]+")){
   int decimal=Integer.parseInt(Octal,8);   
   System.out.println("   Decimal Number:"+decimal); 

   String Binary=Integer.toBinaryString(decimal);   
   System.out.println("   Binary number:"+ Binary); 
   
   String hexa=Integer.toHexString(decimal).toUpperCase();   
   System.out.println("   Hexadecimal number:"+ hexa); 
   System.out.println("  "); 
  
 }else{
   System.out.println("   Invalid input..." ); 
   System.out.println("  "); 
 }
}
//Hexadecimal Converter   
   
  public static void HexadecimalConverter(Scanner input){  
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                    Hexadecimal Converter                           |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 
  
   System.out.print("Enter an Hexadecimal number:" ); 
   String Hexadecimal=input.next();  
   System.out.println("  ");    

  if(Hexadecimal.matches("[0-9A-Fa-f]+")){
   int decimal=Integer.parseInt(Hexadecimal,16);   
   System.out.println("   Decimal number:"+decimal); 

   String Binary=Integer.toBinaryString(decimal);   
   System.out.println("   Binary number:"+ Binary); 

   String Octal=Integer.toOctalString(decimal);   
   System.out.println("   Octal number:"+ Octal); 
   System.out.println("  "); 
    
 }else{
   System.out.println("   Invalid input..." ); 
   System.out.println("  "); 
      }
   }

//Roman Number 
  public static void RomanNumberConverter(Scanner input){
		boolean running=true;  
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                    Roman Number Converter                          |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  ");
    
   while(running){
   System.out.println("    [01] Decimal Number to Roman Number Converter   "); 
   System.out.println("    [02] Roman Number to Decimal Number Converter      ");
   System.out.println("  ");
    
   System.out.print("Enter an option:" ); 
   int option=input.nextInt();  

   switch(option){
	   case 1:
	    DecimalNumbertoRomanNumberConverter(input);
	    break;      
	   default:
	    System.out.println("Invalid Option");
   }
   System.out.print("Do you want to go to homepage (Y/N) ->" ); 
   String choice=input.next();    
   if(!choice.equalsIgnoreCase("Y")){
       running = false;
    }
   }
   input.close();

}
//– Decimal - Roman 
  public static void DecimalNumbertoRomanNumberConverter(Scanner input){ 
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|             Decimal Number to Roman Number Converter               |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  ");
   
   System.out.print("Enter an  Decimal Number:" ); 
   int num1=input.nextInt();  
   System.out.println("  ");      	
	
  if(num1>0 && num1<=3999){
	  
   String[] romanSymbols=
     {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
   int[] values=
     {1000,900,500,400,100,90,50,40,10,9,5,4,1};
     
   StringBuilder roman=new StringBuilder();
   
   for(int i=0;i<values.length;i++){
	   while(num1>=values[i]){
		   num1-=values[i];
		   roman.append(romanSymbols[i]);
	   }
   }
        
   System.out.println("   Roman Number:"+ roman.toString());   
   System.out.println("  ");
    
 }else{
   System.out.println("   Invalid input..." ); 
   System.out.println("  ");     
	}    
 }
}
//Roman - Decimal

   



























