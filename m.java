package mess;


	import java.util.Scanner;

	public class m {
	    static Scanner scanner = new Scanner(System.in);

	    public static void main(String[] args) {
	        double balance = 0;
	        boolean isRunnig = true;
	        int choice;

	        while (isRunnig) {
	            System.out.println("***************");
	            System.out.println("BANKING PROGRAM");
	            System.out.println("***************");
	            System.out.println("1.show balance");
	            System.out.println("2.deposit");
	            System.out.println("3.withdraw");
	            System.out.println("4.exit");
	            System.out.println("***************");

	            System.out.println("enter your choice (1-4)");
	            choice = scanner.nextInt();

	            switch (choice) {
	                case 1:
	                    showBalance(balance);
	                    break;
	                case 2:
	                    balance += deposit();
	                    break;
	                case 3:
	                    balance -= withdraw(balance);
	                    break;
	                case 4:
	                    isRunnig = false;
	                    break;
	                default:
	                    System.out.println("invalid choice");
	                    break;
	            }
	        }

	        System.out.println("***************");
	        System.out.println("thank you! have a nice day");
	        System.out.println("***************");

	        scanner.close();
	    }

	    static void showBalance(double balance) {
	        System.out.println("***************");
	        System.out.printf("$%.2f\n", balance);
	    }

	    static double deposit() {
	        double amount;
	        System.out.print("enter an amount to be deposited: ");
	        amount = scanner.nextDouble();
	        if (amount < 0) {
	            System.out.println("amount can't be negative");
	            return 0;
	        } else {
	            return amount;
	        }
	    }

	    static double withdraw(double balance) {
	        double amount;
	        System.out.print("enter amount to be withdrawn: ");
	        amount = scanner.nextDouble();
	        if (amount > balance) {
	            System.out.println("insufficient funds");
	            return 0;
	        } else if (amount < 0) {
	            System.out.println("amount can't be negative");
	            return 0;
	        } else {
	            return amount;
	        }
	    }

	            




	}


