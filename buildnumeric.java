import java.util.Scanner;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.FileWriter;
class buildnumeric{
	String input(Scanner sc){
		return sc.nextLine();
	}
	String [] split(String name){
		return name.split("[ ]");
	}
	char [] loop (String newname[]){
		char number [] = new char [newname.length];

		for(int i=0;i<newname.length;i++){
			newname[i] = newname[i].toLowerCase();
			if(newname[i].equals("one")){
				number[i] = '1';
			}else if(newname[i].equals("two")){
				number[i] = '2';
			}else if(newname[i].equals("three")){
				number[i] = '3';
			}else if(newname[i].equals("four")){
				number[i] = '4';
			}else if(newname[i].equals("five")){
				number[i] = '5';
			}else if(newname[i].equals("six")){
				number[i] = '6';
			}else if(newname[i].equals("seven")){
				number[i] = '7';
			}else if(newname[i].equals("eight")){
				number[i] = '8';
			}else if(newname[i].equals("nine")){
				number[i] = '9';
			}else if(newname[i].equals("zero")){
				number[i] = '0';
			}else{
				number[i] = '\0'; 
			}
		}
		return number;
	}
	int parse(char number[]){
		String stringnumber = "";

		for(int i=0;i<number.length;i++){
			if(number[i] != '\0'){
				stringnumber += number[i];
			}
		}
		try{
			return Integer.parseInt(stringnumber);
		}catch(NumberFormatException e){
			return -1;
		}
	}
	double cal (int intgnumber ,int intgnumber1,char operand){
		double allnumber =0;

		if(operand == '+'){
			allnumber = intgnumber + intgnumber1;
		}else if(operand == '-'){
			allnumber = intgnumber - intgnumber1;
		}else if(operand == '*'){
			allnumber = intgnumber * intgnumber1;
		}else if(operand == '/'){
			if(intgnumber1 == 0){
				System.out.println("error divide by zero");
				return 0;
			}else{
				allnumber = (double) intgnumber / intgnumber1;
			}
		}
		return allnumber;
	}
	void print(double numbersssssssss ,int intgnumber,int intgnumber1,char operand){
		System.out.println(intgnumber +""+operand+""+intgnumber1+"="+numbersssssssss);
	}
	String newtype(int numbersssssssss){
		char newnumber[] = String.valueOf(numbersssssssss).toCharArray();
		String numberic = "";
		for(int i=0;i<newnumber.length;i++){
			if(newnumber[i] == '1'){
				numberic += "one ";
			}else if(newnumber[i] == '2'){
				numberic += "two ";
			}else if(newnumber[i] == '3'){
				numberic += "three ";
			}else if(newnumber[i] == '4'){
				numberic += "four ";
			}else if(newnumber[i] == '5'){
				numberic += "five ";
			}else if(newnumber[i] == '6'){
				numberic += "six ";
			}else if(newnumber[i] == '7'){
				numberic += "seven ";
			}else if(newnumber[i] == '8'){
				numberic += "eight ";
			}else if(newnumber[i] == '9'){
				numberic += "nine ";
			}else if(newnumber[i] == '0'){
				numberic += "zero ";
			}
		}
		return numberic;
	}
	public static void main(String[] args){
		buildnumeric ob = new buildnumeric();
		Runtime rm = Runtime.getRuntime();
		try{			
			FileWriter fw = new FileWriter("buildnumberic.txt");
			Scanner sc = new Scanner (System.in);
			String name = ob.input(sc);
			char operand = sc.next().charAt(0);
			sc.nextLine();
			String name1 = ob.input(sc);
			String newname[] = ob.split(name);
			char number[] = ob.loop(newname);
			int intgnumber = ob.parse(number);
			String newname1[] = ob.split(name1);
			char number1[] = ob.loop(newname1);
			int intgnumber1 = ob.parse(number1);
			if(intgnumber == -1 || intgnumber1 == -1){
				System.out.println("invalid input");
				return;
			}
			double numbersssssssss = ob.cal(intgnumber , intgnumber1, operand);
			ob.print(numbersssssssss,intgnumber,intgnumber1,operand);
			int numberstring = (int)(numbersssssssss);
			String newtype = ob.newtype(numberstring);
			fw.write(String.valueOf(intgnumber)+" "+operand+" "+String.valueOf(intgnumber1)+" = ");
			fw.write(String.valueOf(numberstring)+"\n");
			fw.write(newtype);
			fw.close();
			rm.exec("notepad buildnumberic.txt");			
		}catch(IOException e){
			System.out.println("file error");
		}
	}
}
