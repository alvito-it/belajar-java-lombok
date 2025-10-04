package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.FileHelper;
import org.junit.jupiter.api.Test;

public class CleanupTest {
    @Test
    void create() throws Exception {
        String result = FileHelper.loadFile("pom.xml");
        System.out.println(result);
    }
}
