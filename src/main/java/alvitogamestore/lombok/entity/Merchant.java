package alvitogamestore.lombok.entity;

import lombok.*;

@Getter
@Setter
@RequiredArgsConstructor
public class Merchant {
    private final String id;

    private String name;
}
