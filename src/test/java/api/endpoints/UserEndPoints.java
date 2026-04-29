package api.endpoints;

import api.payload.User;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

public class UserEndPoints {

    public static Response createUser(User payload){

        return RestAssured.given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(Routes.POST_CREATE_USER);
    }

    public static Response readUser(String username){
        return RestAssured.given()
                .pathParam("username",username)
                .when()
                .get(Routes.GET_USER);
    }

    public static Response updateUser(String username,User payload){
        return RestAssured.given()
                .pathParam("username",username)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .put(Routes.PUT_UPDATE_USER);
    }

    public static Response deleteUser(String username){
        return RestAssured.given()
                .pathParam("username",username)
                .when()
                .delete(Routes.DELETE_USER);
    }


}
