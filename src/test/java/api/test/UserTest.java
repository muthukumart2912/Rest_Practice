package api.test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import api.utilities.ExcelUtils;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

public class UserTest {

    private Faker faker;
    private User user;

    static{
        Properties porp = new Properties();
        InputStream in = UserTest.class.getClassLoader().getResourceAsStream("config.properties");


    }

    private static final Logger logger = LogManager.getLogger(UserTest.class);

    @BeforeTest
    public void setUp(){
        faker = new Faker();

    }


    @Test(dataProvider = "userData", dataProviderClass = DataProviders.class)
    public void createUserTest(Map<String,String> testdata){
        logger.info("-----------start----------------");
        User user = User.builder()
                .id(Integer.parseInt(testdata.get("UserId")))
                .username(testdata.get("UserName"))
                .firstName(testdata.get("FirstName"))
                .lastName(testdata.get("LastName"))
                .email(testdata.get("Email"))
                .password(testdata.get("Password"))
                .phone(testdata.get("Phone"))
                .userStatus(Integer.parseInt(testdata.get("UserStatus")))
                .build();

        Response createResponse = UserEndPoints.createUser(user);
        createResponse.then().log().all();
        logger.info("-----------start----------------");
        Assert.assertEquals(createResponse.getStatusCode(), 200);

        Response getResponse = UserEndPoints.readUser(user.getUsername());
        getResponse.then().log().all();
        logger.info("-----------start----------------");
        logger.debug("Debug info");
        logger.info("Normal flow");
        logger.error("Failure happened");
        Assert.assertEquals(getResponse.getStatusCode(), 200);

        logger.info("---------end----------");
    }

//    @Test(priority = 2,dependsOnMethods = "createUserTest",dataProvider = "userData",dataProviderClass = DataProviders.class)
//    public void getUser(Map<String,String> testdata){
//
//        System.out.println(testdata.get("UserName"));
//        String username = testdata.get("UserName");
//        Response response = UserEndPoints.readUser(username);
//        response.then().log().all();
//        Assert.assertEquals(response.getStatusCode(),200);
//    }
}
