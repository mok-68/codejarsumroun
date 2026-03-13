import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.File;
class ctest{
	public static void main(String [] args){
		String name = "";
		try{
			int check [] = new int [3];
			Scanner sc = new Scanner(new File("ctest.txt"));
			int Line=0;
			for(;sc.hasNextLine();){
				name = sc.nextLine();	
				Line++;
			char newname [] = name.toCharArray();
			
			
			for(int i=0;i<newname.length;i++){
				if(Character.isUpperCase(newname[i])){
					check[0]++;
				}else if(Character.isLowerCase(newname[i])){
					check[1]++;
				}else if(Character.isDigit(newname[i])){
					check[2]++;
				}
				
			}
			}
			System.out.println(check[0]+" Upper");
			System.out.println(check[1]+" Lower");
			System.out.println(check[2]+" digit");
			System.out.println(Line +" Line");
			sc.close();
		}catch(FileNotFoundException fnfe){
		
		}
		
	}
}
