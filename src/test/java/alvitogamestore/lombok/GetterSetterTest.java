package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Customer;
import org.junit.jupiter.api.Test;

public class GetterSetterTest {
    @Test
    void example() {
        Customer customer = new Customer();
        customer.setId("22");
        customer.setName("Alvito");

        System.out.println(customer.getId());
        System.out.println(customer.getName());
    }
}
