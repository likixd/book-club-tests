package tests;

public class TestData {

    public static final String LOGIN_USERNAME = "rimma";
    public static final String LOGIN_PASSWORD = "rimma123";
    public static final String LOGIN_WRONG_PASSWORD = "rimma12";
    public static final String LOGIN_EMPTY = "";
    public static final String LOGIN_LONG_USERNAME = "123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890AAA";

    public static final String LOGIN_TOKEN_PREFIX = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9";
    public static final String LOGIN_WRONG_CREDENTIALS_ERROR = "Invalid username or password.";
    public static final String LOGIN_EMPTY_CREDENTIAL_ERROR = "This field may not be blank.";

    public static final String REGISTRATION_EXISTING_USER_ERROR =
            "A user with that username already exists.";

    public static final String REGISTRATION_IP_REGEXP =
            "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}"
                    + "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$";

    public static final String REGISTRATION_LONG_USER_ERROR =
            "Ensure this field has no more than 150 characters.";

    public static final String LOGOUT_WRONG_TOKEN = "test";
    public static final String LOGOUT_WRONG_TOKEN_DETAIL_ERROR = "Token is invalid";
    public static final String LOGOUT_WRONG_TOKEN_CODE_ERROR = "token_not_valid";
    public static final String LOGOUT_TOKEN_EMPTY = "";
    public static final String LOGOUT_TOKEN_EMPTY_DETAIL_ERROR = "This field may not be blank.";
}
