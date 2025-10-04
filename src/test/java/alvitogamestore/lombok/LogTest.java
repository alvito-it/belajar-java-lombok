package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.FileHelper;
import org.junit.jupiter.api.Test;

public class LogTest {
    @Test
    void create() {
        String result = FileHelper.loadFile("pom.xml");
        System.out.println(result);
    }
}
