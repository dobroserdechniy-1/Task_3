package config;

public class Config {
    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    public static final String URL_REGISTER_PAGE = BASE_URL + "/register";
    public static final String URL_LOGIN_PAGE = BASE_URL + "/login";
    public static final String URL_RECOVERY_PASSWORD_PAGE = BASE_URL + "/forgot-password";

    public static final String API_BASE_URL = BASE_URL + "/api";
    public static final String API_CREATE_USER = API_BASE_URL + "/auth/register";
    public static final String API_DELETE_USER = API_BASE_URL + "/auth/user";
}