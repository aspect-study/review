package iLabisu;

public class UserInfo {

	String name, age, address, sex, birthday;
	String LRN, phoneNum, GWA;
	String ProgramVerification;
	String YearVerification;
	Object SemesterVerification;
	

	


	



	static void introduceUser(String name, String age, String address, String sex, String birthday, String LRN, String phoneNum, String GWA, String ProgramVerification, String YearVerification,  String SemesterVerification ) {
		
		System.out.printf("""
				\n
				Hello, %s
				Eto ang iyong impormasyon
				
				Name: %s
				Age: %s 
				Address: %s
				LRN: %s
				Sex: %s
				Birthday: %s
				Phone Number: %s
				GWA: %s
				Program: %s
				Year: %s
				Semester: %s
				Payment Status:
				\n
				""" , name, name, age, address, LRN, sex, birthday, phoneNum, GWA, ProgramVerification, YearVerification, SemesterVerification);
		
	}
	
	
	static void println (String word) {
		System.out.println(word);
	}
	//print only
	static void print (String word) {
		System.out.print(word);
	}
	
	
}
