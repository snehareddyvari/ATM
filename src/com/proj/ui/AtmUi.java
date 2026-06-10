package com.proj.ui;
import com.proj.model.Card;
import com.proj.model.User;
import com.proj.service.AtmService;
import com.proj.service.AuthenticationService;
import java.util.Scanner;

public class AtmUi {
	private AuthenticationService authService = new AuthenticationService();
	
	private AtmService atmService = new AtmService();
	
	private Scanner sc = new Scanner(System.in);
	
	public void start (User user) {
		System.out.println("select Language:");
		System.out.println("1.English\n 2.Hindi\n 3.Telugu");
		sc.nextInt();
		sc.nextLine();
		
		while(true) {
			System.out.println("\n----ATM MENU-----");
			
			System.out.println("1.withdraw");
			System.out.println("2.Deposite");
			System.out.println("3.Check balance");
			System.out.println("4.Exit");
			
			System.out.println("Choose Option:");
			   int choice =sc.nextInt();
			   if(choice==4) {
				   System.out.println("Thank You! Visit Again");
				   break;
			   }
			   double amount =0;
			   
			   if (choice ==1) {
				   System.out.println("Enter amount to withdraw:");
				   sc.nextDouble();
				   sc.nextLine();
			   }
			   else if(choice ==2) {
				   System.out.println("Enter amount to deposite :");
				   amount =sc.nextDouble();
				   sc.nextLine();
			   }
			   
			   System.out.println("Enter Pin:");
			   int pin =sc.nextInt();
			   sc.nextLine();
			    	
			   if(!authService.validatePin(pin, user.getCard())) {
				   System.out.println("Incorrect Pin");
				   continue;
			   }
			   switch(choice) {
			   case 1:
				   if(atmService.withdraw(user.getCard().getAccount(),amount)) {
					   System.out.println("please collect your cash");
				   }
				   else {
					   System.out.println("Insufficent balance");
					    break;
				   }
				   
			   case 2:
				   
				   atmService.deposite(user.getCard().getAccount(), amount);
				   System.out.println("Amount Deposited");
				    break;
				    
			   case 3:
				   double bal = atmService.checkBalance(user.getCard().getAccount());
				   
				   System.out.println("Your Balance"+bal);
				   break;
				   
			   }
			   
		}
	}
}