package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Customer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EqualsHashCodeTest {
    @Test
    void example() {
        Customer customer1 = new Customer("100", "Alvito");
        Customer customer2 = new Customer("100", "Toni");

        Assertions.assertEquals(customer1, customer2);
        Assertions.assertEquals(customer1.hashCode(), customer2.hashCode());
    }
}
