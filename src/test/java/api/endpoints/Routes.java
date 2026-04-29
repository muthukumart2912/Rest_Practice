package api.endpoints;

public final class Routes {

    public static  String BASE_URL = "https://petstore.swagger.io/v2";

    //user
    public static final String POST_CREATE_USER = BASE_URL + "/user";
    public static final String GET_USER = BASE_URL + "/user/{username}";
    public static final String PUT_UPDATE_USER = BASE_URL + "/user/{username}";
    public static final String DELETE_USER  =BASE_URL + "/user/{username}";

}
