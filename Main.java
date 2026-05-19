package iLabisu;

import java.util.Scanner;


public class Main {
	
	
	static int programLevel, userProgram;
	static Scanner s = new Scanner(System.in);
	static String [] userInfo = {"Enter your first name: ","Enter your age: ",
			"Enter your Address: ", "Enter your LRN: ", "Enter your Sex: ", 
			"Enter your Birthday: ", "Enter your Phone Number: ", "Enter your GWA: "};//put in another class
	
		
	
	public static void main(String[] args) {
		
		
		for(int i = 0; i < userInfo.length; i++) {
			print(userInfo[i]);
			userInfo[i] = s.nextLine();
		}
		
		
		
	
		
			
			print("""
					 \n 
					Register Succesful! Please \n Choose your Program Level.
					 \n
					""");
			
			
			Option.showOptionProgramLevel();
			print("Choose your program level: ");
			programLevel = s.nextInt();
			s.nextLine();
			
			Option.programLevelOption(programLevel);
			print("Choose your program: ");
			userProgram = s.nextInt();
			s.nextLine();
			
			Option.userProgramOption(programLevel, userProgram);
			
	
			UserInfo.introduceUser(userInfo[0], userInfo[1], userInfo[2], userInfo[3], userInfo[4], userInfo[5], userInfo[6], userInfo[7], Option.verifyProgram, Option.verifyYear,  Option.verifySemester);

			
	}
	
	
	
	//print line
		static void println (String word) {
			System.out.println(word);
		}
		//print only
		static void print (String word) {
			System.out.print(word);
		}

}
