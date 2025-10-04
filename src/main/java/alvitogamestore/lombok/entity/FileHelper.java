package alvitogamestore.lombok.entity;

import lombok.Cleanup;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import java.io.FileReader;
import java.util.Scanner;

@Slf4j
public class FileHelper {
    @SneakyThrows
    public static String loadFile(String file) {
//        FileReader fileReader = null;
//
//        try {
//            fileReader = new FileReader(file);
//
//            Scanner scanner = null;
//
//            try {
//                scanner = new Scanner(fileReader);
//            } finally {
//                if(scanner != null) {
//                    scanner.close();
//                }
//            }
//        } finally {
//            if(fileReader != null) {
//                fileReader.close();
//            }
//        }

        log.info("Load file {}", file);

        @Cleanup FileReader fileReader = new FileReader(file);
        @Cleanup Scanner scanner = new Scanner(fileReader);

        StringBuilder stringBuilder = new StringBuilder();
        while (scanner.hasNextLine()) {
            stringBuilder.append(scanner.nextLine()).append("\n");
        }

        return stringBuilder.toString();
    }
}
