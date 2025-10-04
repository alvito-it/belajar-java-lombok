package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Member;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NonNullTest {
    @Test
    void createWithNullConstructor() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            Member member = new Member(null, null);
        });
    }

    @Test
    void createWithNullSetterMethod() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            Member member = new Member("1", "Alvito");
            member.setId(null);
            member.setName(null);
        });
    }

    @Test
    void createWithNullMethodParameter() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            Member member = new Member("1", "Alvito");
            member.sayHello(null);
        });
    }
}
