package models.registration.models_examples.pojo;

public class RegistrationBodyModelPojo   {
    String username;
    String password;

//конструктор (использовать с не более 4х переменных
//    public RegistrationBodyModelPojo(String username, String password){
//        this.username = username;
//        this.password = password;
//    }
// пустой тоже должен быть
//    public RegistrationBodyModelPojo(String username, String password) {}


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "{\"username\":\"" + username + "\", \"password\": \"" + password + "\"}";
    }
}
