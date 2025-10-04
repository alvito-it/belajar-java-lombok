package alvitogamestore.lombok;

import alvitogamestore.lombok.entity.Person;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class BuilderTest {
    @Test
    void createWithConstructor() {
        List<String> hobbies = new ArrayList<>();
        hobbies.add("Game");
        hobbies.add("Movie");
        hobbies.add("Football");

        Person person = new Person("1", "Alvito", 22, hobbies);

    }

    @Test
    void createWithSetterMethod() {
        List<String> hobbies = new ArrayList<>();
        hobbies.add("Game");
        hobbies.add("Movie");
        hobbies.add("Football");

        Person person = new Person();
        person.setId("1");
        person.setName("Alvito");
        person.setAge(22);
        person.setHobbies(hobbies);
    }

    @Test
    void createWithBuilder() {
        List<String> hobbies = new ArrayList<>();
        hobbies.add("Game");
        hobbies.add("Movie");
        hobbies.add("Football");

        Person person = Person.builder()
                .id("1")
                .name("Alvito")
                .age(22)
                .hobbies(hobbies)
                .build();
    }

    @Test
    void createWithBuilderSingular() {
        Person person = Person.builder()
                .id("1")
                .name("Alvito")
                .age(22)
                .hobby("Game").hobby("Movie").hobby("Football")
                .build();

        System.out.println(person);
    }
}
