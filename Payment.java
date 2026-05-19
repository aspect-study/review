package iLabisu;

import java.util.Scanner;

public class Payment {

	static int opt, topt, userMoney;
	static float Total, userPay;
	static String tNumber;
	static String gNumber;
	static String name;
	static float change;
	static float nbalance;
	
	
	static Scanner p = new Scanner(System.in);
	
	
	
	static float getTotal (float getTotal) {
		
		 Total = getTotal ;
		
		return getTotal;}
	
	static int paymentOption(int opt) {
		
		switch(opt) {
		
		case 1:
			System.out.println("""
					1. Cash
					2. Gcash
					3. Bank
					""");
			break;
		case 2:
			System.out.println("""
					1. 2 payment
					2. 3 payment
					3. 4 payment
					""");
			break;
		
		}
		return opt;
	}
	
	static void printOption() {
		
		System.out.println("""
				1. Cash
				2. Installment
				""");
	}
	
	
	
	static void paymentCash() {
		
		System.out.println("enter your amount of money: ");
		userPay = Integer.parseInt(p.nextLine());
		
		Transaction();
		
	}
	
static void paymentGcash() {
		
		
		System.out.println("enter your transaction number: ");
		tNumber = p.nextLine();
		System.out.println("enter your name              : ");
		name = p.nextLine();
		System.out.println("enter your gcash  number     : ");
		gNumber = p.nextLine();
		System.out.println("enter your amount of money: ");
		userPay = Integer.parseInt(p.nextLine());
		Transaction();
		
	}

static void paymentBank() {
	
	
	
	System.out.println("enter your bank transaction number: ");
	tNumber = p.nextLine();
	System.out.println("enter your name                   : ");
	name = p.nextLine();
	System.out.println("enter your bank  number           : ");
	gNumber = p.nextLine();   
	System.out.println("enter your amount of money: ");
	userPay = Integer.parseInt(p.nextLine());
	Transaction();
	
}
	
	
	
static void Transaction(){
		
		change = userPay - Total;
		 nbalance = Total - userPay;
		
		if (userPay >= Total) System.out.println( "ang barya mo ay " +change);
		else System.out.println("your balancde is: " + nbalance);
		
		
	}

static void payment2() {

	
	float downpayment = Total * 0.20f; float balance = Total - downpayment; float months = balance / 2;
	
	System.out.printf("""
			Here is the downpayment: %.2f
			Please pay your downpayment:   """, downpayment );
	userPay = Float.parseFloat(p.nextLine()); 
	
	float change = userPay - downpayment;
	if (userPay >= downpayment){
		
		if (change == 0) System.out.println( "downpayment successful");
		if (change > 0) System.out.printf( "you have a change of %.2f  \ndownpayment successful", change);
	}
	else System.out.print("ang bayad mo dapat is equal to downpayment");
	
	System.out.println("Pay :"+ months + " Next month");	
	
}	

static void payment3() {
	
	float downpayment = Total * 0.20f; float balance = Total - downpayment; float months = balance / 3;
	
	System.out.printf("""
			Here is the downpayment: %.2f
			Please pay your downpayment:   """, downpayment );
	userPay = Float.parseFloat(p.nextLine()); 
	
	float change = userPay - downpayment;
	if (userPay >= downpayment){
		
		if (change == 0) System.out.println( "downpayment successful");
		if (change > 0) System.out.printf( "you have a change of %.2f  \ndownpayment successful", change);
	}
	else System.out.print("ang bayad mo dapat is equal to downpayment");
	
	System.out.println("Pay :"+ months + " Next month");	
	
}	

static void payment4() {
	
	float downpayment = Total * 0.20f; float balance = Total - downpayment; float months = balance / 4;
	
	System.out.printf("""
			Here is the downpayment: %.2f
			Please pay your downpayment:   """, downpayment );
	userPay = Float.parseFloat(p.nextLine()); 
	
	float change = userPay - downpayment;
	if (userPay >= downpayment){
		
		if (change == 0) System.out.println( "downpayment successful");
		if (change > 0) System.out.printf( "you have a change of %.2f  \ndownpayment successful", change);
	}
	else System.out.print("ang bayad mo dapat is equal to downpayment");
	
	System.out.println("Pay :"+ months + " Next month");	
	
}	

static int paymentProcess(int opt, int topt) {
	
	switch(opt) {
	
	case 1:
		
		switch(topt) {
		
		case 1://cash
			paymentCash();
			break;
		case 2://gcash
			paymentGcash();
			break;
		case 3://bank
			paymentBank();
			break;
		
		}
		break;
		
	case 2:
		
		switch(topt) {
					
		case 1:	// 2 payment 	
			 payment2();
			break;
		case 2: //3 payment
			payment3();
			break;
		case 3: //4 payment
			payment4();
			break;
					
					}
					break;
				
				}
	return topt;
}	


static void paymentBankSummary() {
	
	System.out.printf("""
			════════════════════════════════════════════════════════════
									Payment Recipt
			------------------------------------------------------------
			Recipt# 0001
			
			Name: %s
			
			Amount Paid            : PHP%.2f
			Bank Transaction #     : %s
			Bank Acc. Number       : %s
			Payment Method         : Bank
			
			Description: Enrollment Fee
			
			Thank you for enrolling!
			------------------------------------------------------------
			════════════════════════════════════════════════════════════
			""", name, userPay, tNumber, gNumber);


}

static void paymentGcashSummary() {
	
	System.out.printf("""
			════════════════════════════════════════════════════════════
									Payment Recipt
			------------------------------------------------------------
			Recipt# 0001
			
			Name: %s
			
			Amount Paid            : PHP%.2f
			Gcash Transaction #    : %s
			Bank Acc. Number       : %s
			Payment Method         : Bank
			
			Description: Enrollment Fee
			
			Thank you for enrolling!
			------------------------------------------------------------
			════════════════════════════════════════════════════════════
			""", name, userPay, tNumber, gNumber);
	
	
}

static void paymentCashSummary() {
	
	System.out.printf("""
			════════════════════════════════════════════════════════════
									Payment Recipt
			------------------------------------------------------------
			Recipt# 0001
			
			Name: %s
			
			Amount Paid: PHP%.2f
			Payment Method: Cash
			
			Description: Enrollment Fee
			
			Thank you for enrolling!
			------------------------------------------------------------
			════════════════════════════════════════════════════════════
			""", Main.userInfo[0], userPay);


}
				
}
