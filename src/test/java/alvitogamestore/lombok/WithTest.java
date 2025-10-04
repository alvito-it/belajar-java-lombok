package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Register;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WithTest {
    @Test
    void create() {
        Register register1 = new Register("Alvito", "Alvito", "Alvito");
        Register register2 = register1.withUsername("Madisyahputra");

        Assertions.assertEquals(register1.getPassword(), register2.getPassword());
        Assertions.assertNotEquals(register1.getUsername(), register2.getUsername());
    }
}
