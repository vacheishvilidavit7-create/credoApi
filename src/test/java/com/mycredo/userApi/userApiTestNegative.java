package com.mycredo.userApi;

import com.mycredo.ApiRequest;
import com.mycredo.data.UserData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(com.mycredo.listeners.SQLiteTestListener.class)
public class userApiTestNegative extends BaseTest {
    ApiRequest api = new ApiRequest();

    @Test(dataProvider = "userNegativeCases", dataProviderClass = UserData.class)
    public void testUserApi(String query, String value, int status, String errMsg) {
        api.apiRequest(query, value).then()
                .statusCode(status)
                .andErrorMessageShouldBe(errMsg);

    }
}
