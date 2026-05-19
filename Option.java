package iLabisu;

import java.util.Scanner;

public class Option {

	
	
	public static int userProgram, userYear, userSemester;
	public static int option, toption, userMoney;
	public static String verifyProgram, verifyYear, verifySemester;
	
	static Scanner s = new Scanner(System.in);
	
	static void showOptionProgramLevel(){
		System.out.println("""
				Mamili ka
        		1. Graduate
        		2. Undegraduate
				""");
	}
	
	static void showOptionYear(){
		System.out.println("""
				Mamili ka
        		1. Graduate
        		2. Undegraduate
				""");
	}
	
static	int programLevelOption (int userProgramLevel){
		
		
		switch (userProgramLevel) {
		
		case 1:
			System.out.println("""
					\n
					1 Master in Information Technology (MIT)
					2 Bachelor of Library in Information Science  (BLIS)
					""");
			break;
		case 2:
			System.out.println("""
					\n
					1 Bachelor of Science in Informations Systems (BSIS) BPO Track
					2 Bachelor of Science Computer Science (BSCS) Data Mining Track
					3 Bachelor of Science Data Science Analytics (BSDSA)
					4 Bachelor of Science in Information Technology (BSIT) WMAD Track
					5 Bachelor of Science in Information Technology (BSIT) NETSEC Track
				
					""");
			break;
		default:
			System.out.println("error");
			break;
		
		}
		return userProgramLevel;
	}
	
	static int userProgramOption (int userProgramLevel, int userProgram){
	
		
		switch (userProgramLevel) {
			
		case 1:
			
			switch(userProgram) {
			case 1:
				//eto pa lang yung naayos ko na part
				//initialize MIT and then show year
				gMIT a = new gMIT();
				verifyProgram = gMIT.verifyProgram;
				
				
				a.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				a.optionYear(userYear);
				
				verifyYear = gMIT.verifyYear;
				
				
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				a.optionSemester(userYear, userSemester);
				
				verifySemester = gMIT.verifySemester;
				
				//Payment.pA(gMIT.pera());
				Payment.getTotal(gMIT.totalMoney());
				Payment.printOption();
				
				System.out.print("Enter your payment option: ");
				option = Integer.parseInt(s.nextLine());
				Payment.paymentOption(option);
				
				System.out.print("Enter your payment process: ");
				toption = Integer.parseInt(s.nextLine());
				Payment.paymentProcess(option, toption);
				
				Payment.paymentCashSummary();
				break;
			case 2:
				//initialize MIT and then show year
				gBLIS b = new gBLIS();
				verifyProgram = gMIT.verifyProgram;
				b.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				b.optionYear(userYear);
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				b.optionSemester(userYear, userSemester);
				break;
			}
			break;
		
		case 2:
			
			switch(userProgram) {
			case 1:
				uBSIS c = new uBSIS();
				verifyProgram = gMIT.verifyProgram;
				c.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				c.optionYear(userYear);
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				c.optionSemester(userYear, userSemester);
				break;
			case 2:
				uBSCS d = new uBSCS();
				verifyProgram = gMIT.verifyProgram;
				d.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				d.optionYear(userYear);
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				d.optionSemester(userYear, userSemester);
				break;
			case 3:
				uBSDSA e = new uBSDSA();
				verifyProgram = gMIT.verifyProgram;
				e.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				e.optionYear(userYear);
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				e.optionSemester(userYear, userSemester);
				break;
			case 4:
				uBSITW f = new uBSITW();
				verifyProgram = gMIT.verifyProgram;
				f.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				f.optionYear(userYear);
				
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				f.optionSemester(userYear, userSemester);
				break;
			case 5:
				uBSITN g = new uBSITN();
				verifyProgram = gMIT.verifyProgram;
				g.showOptionYear();
				System.out.print("Choose your year: ");
				userYear = Integer.parseInt(s.nextLine());
				g.optionYear(userYear);
				
				System.out.print("Choose your Semester: ");
				userSemester = Integer.parseInt(s.nextLine());
				g.optionSemester(userYear, userSemester);
				break;
			
			}
		break;	
		}
		return userProgram;
	}
	

	
}
	

