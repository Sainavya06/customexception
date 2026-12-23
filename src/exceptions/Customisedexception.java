package exceptions;
class InsufficientBalenceException extends Exception{
	InsufficientBalenceException(String message){
		super(message);
	}
}
public class Customisedexception {
	static void withdraw(int balance,int amount) throws InsufficientBalenceException{
		if(amount>balance) {
			throw new InsufficientBalenceException(
		"insufficient balance");
	}
		System.out.println("Withdraw complete");
	}
	public static void main(String[] args) {
		int balance = 100000; //if  lesser raises error
		try {
			withdraw(balance,5000);
		}
		catch(InsufficientBalenceException e) {
			System.out.println(e.getMessage());
		}
	}

}
