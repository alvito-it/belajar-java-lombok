package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Customer;
import alvitogamestore.lombok.entity.Login;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConstructorTest {
    @Test
    void constructor() {
        Customer customer = new Customer("22", "Alvito");

        Assertions.assertEquals("22", customer.getId());
        Assertions.assertEquals("Alvito", customer.getName());
    }

    @Test
    void staticMethod() {
        Login login = Login.create("Alvito", "Alvito_123");

        Assertions.assertEquals("Alvito", login.getUsername());
        Assertions.assertEquals("Alvito_123", login.getPassword());
    }
}
