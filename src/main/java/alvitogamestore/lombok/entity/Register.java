package alvitogamestore.lombok.entity;

import lombok.Value;
import lombok.With;

@Value
@With
public class Register {
    String username;

    String password;

    String confirmPassword;
}
