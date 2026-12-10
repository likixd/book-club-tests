package models.registration.lombok;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//для работы с конструктором
//@AllArgsConstructor
//@NoArgsConstructor
public class RegistrationBodyModelLombok {
    String username;
    String password;

}
