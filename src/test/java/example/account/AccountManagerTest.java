package example.account;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class AccountManagerTest {

    @Test
    void givenCustomerWithSufficientBalance_whenWithdraw_thenSucceed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);

        // Act
        String result = am.withdraw(c, 500);

        // Assert
        assertThat(result).isEqualTo("success");
        assertThat(c.getBalance()).isEqualTo(500);
    }
    @Test
    void givenCustomerWithInsufficientBalanceWithinAllowedCreditNotVip_whenWithdraw_thenSucceed(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(100);
        customer.setCreditAllowed(true);

        // Act
        String result = am.withdraw(customer, 200);

        // Assert
        assertThat(result).isEqualTo("success");
        assertThat(customer.getBalance()).isEqualTo(-100);
    }
    @Test
    void givenCustomerWithInsufficientBalanceOutsideAllowedCreditNotVip_whenWithdraw_thenFail(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(100);
        customer.setCreditAllowed(true);

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        assertThat(result).isEqualTo("maximum credit exceeded");
        assertThat(customer.getBalance()).isEqualTo(100);
    }
    @Test
    void givenCustomerWithInsufficientBalanceOutsideAllowedCreditVip_whenWithdraw_thenSucceed(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(100);
        customer.setCreditAllowed(true);
        customer.setVip(true);

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        assertThat(result).isEqualTo("success");
        assertThat(customer.getBalance()).isEqualTo(-4900);
    }
    @Test
    void givenCustomerWithInsufficientBalanceNoCredit_whenWithdraw_thenFail(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(100);

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        assertThat(result).isEqualTo("insufficient account balance");
        assertThat(customer.getBalance()).isEqualTo(100);
    }

    @Test
    void givenCustomer_whenDeposit_thenSetBalance(){
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();

        // Act
        am.deposit(customer, 100);

        // Assert
        int expectedBalance = customer.getBalance();
        assertThat(expectedBalance).isEqualTo(100);
    }
}
