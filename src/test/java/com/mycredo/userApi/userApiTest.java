package com.mycredo.userApi;

import com.mycredo.ApiRequest;
import com.mycredo.data.UserData;
import jdk.jfr.Description;
import org.testng.annotations.*;

@Listeners(com.mycredo.listeners.SQLiteTestListener.class)
public class userApiTest extends BaseTest{
    ApiRequest api = new ApiRequest();


    @Test(dataProvider = "userWithAge", dataProviderClass = UserData.class)
    @Description("Check data when queryParam is age")
    public void testFilterByAge(String query,String value) {
        api.apiRequest(query,value).then().statusCode(200);

    }

    @Test(dataProvider = "userWithGender", dataProviderClass = UserData.class)
    @Description("Check data when queryParam is gender")
    public void testFilterByGender(String query,String value) {
        api.apiRequest(query,value).then().statusCode(200);
    }

    @Test(description = "Check retrieving all users")
    public void testGetAllUsers() {
        api.apiRequest().then().statusCode(200);
    }
}
