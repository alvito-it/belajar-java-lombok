package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Login;
import org.junit.jupiter.api.Test;

public class ToStringTest {
    @Test
    void example() {
        Login login = Login.create("Alvito_02", "Alvito_123");

        System.out.println(login);
    }
}
