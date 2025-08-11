package example.store;

import example.account.AccountManager;
import example.account.Customer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class StoreV2Test {
    AccountManager accountManager = mock(AccountManager.class);

    @Test
    void givenProductWithQ52C42A2ED2AE19A3uantity_whenBuy_thenDecreaseQuantity() {
        // Arrange
        when(accountManager.withdraw(any(), anyInt())).thenReturn("success");
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(4);
        Customer customer = new Customer();

        // Act
        store.buy(product, customer);

        // Assert
        Assertions.assertEquals(3, product.getQuantity());
    }
    @Test
    void givenFailedTransaction_whenBuy_thenThrowRuntimeException(){
        // Arrange
        when(accountManager.withdraw(any(), anyInt())).thenReturn("maximum credit exceeded");
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(4);
        Customer customer = new Customer();

        // Act // Assert
        assertThatThrownBy(() -> store.buy(product, customer))
                .hasMessageStartingWith("Payment failure: ");
        assertThat(product.getQuantity()).isEqualTo(4);

    }
    @Test
    void givenProductWithInsufficientStock_whenBuy_thenThrowRuntimeException(){
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(0);
        Customer customer = new Customer();
        // Act // Assert
        assertThatThrownBy(() -> store.buy(product, customer))
                .hasMessage("Product out of stock");
        assertThat(product.getQuantity()).isEqualTo(0);
    }

}
