package learngautomation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testWithdrawInsufficientFunds {

	@Test
	void testwithdrawInsufficientFund() {
		BankAccount account=new BankAccount(1000);
		assertThrows(IllegalArgumentException.class, 
				() -> {
					account.withdraw(2000);
				}
				
				
				);
		
	}
	

}
