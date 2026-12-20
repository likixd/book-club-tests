package models.registration.models_examples.lombok;


import lombok.Data;

@Data
//для работы с конструктором
//@AllArgsConstructor
//@NoArgsConstructor
public class RegistrationBodyModelLombok {
    String username;
    String password;

}
