package models.registration.models_examples.lombok;

import lombok.Data;

import static java.lang.String.format;
@Data

public class RegistrationResponseModelLombok {
    Integer id;
    String username;
    String firstName;
    String lastName;
    String email;
    String remoteAddr;
}
