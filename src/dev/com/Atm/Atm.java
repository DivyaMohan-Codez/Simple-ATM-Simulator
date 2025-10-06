package dev.com.Atm;

import java.util.Scanner;
public class Atm {

	public static void main(String[] args) {
		 int choice;
		 double balance = 5000;
		 Scanner scr = new Scanner(System.in);
		 do {
			 System.out.println("\nChoose the Option: ");
			 System.out.println("1. Check Balance: ");
			 System.out.println("2. Deposit Cash: ");
			 System.out.println("3. Withdraw Cash: ");
			 System.out.println("4.Exit");
			 System.out.println("Enter Your Option: ");
			 choice= scr.nextInt();
			 switch(choice) {
			 case 1:
				 System.out.println("Current Balance ₹: " +balance);
				 break;
			 case 2:
				 System.out.println("Enter the amount ₹: ");
				 double deposit =scr.nextDouble();
				 if(deposit >0) {
					 balance += deposit;
					 System.out.println("Successfull deposit! ₹:" +deposit);
					 System.out.println("Current Balance ₹:"+balance);
					 
				 }
				 else {
					 System.out.println("Invalid deposit.");
				 }
				 break;
				 
			 case 3:
				 System.out.println("Enter the withdraw Amount ₹: ");
				 double withdraw = scr.nextDouble();
				 if(withdraw >0 && withdraw <= balance) {
					 balance -= withdraw;
					 System.out.println("Successfully Withdraw ! ₹:" +withdraw);
					 System.out.println("Current Balance ₹:" +balance);
					 
				 }
				 else {
					 System.out.println("Insufficient balance or invalid amount!");
				 }
				 break;
				 
			 case 4:
				 System.out.println("Thank you for Using Simple ATM");
				 break;
				 
				 default:
					 System.out.println("Invalid Choice. Please Try again!!");
					 break;
					 
			 }
		 }
		 while(choice!=4);
		 
		 scr.close();
	}

	
}
