package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.FileHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

public class SneakyThrowsTest {
    @Test
    void create() {
        Assertions.assertThrows(FileNotFoundException.class, () -> {
            FileHelper.loadFile("notfound.txt");
        });
    }
}
