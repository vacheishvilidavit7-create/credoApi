package com.mycredo.data;

import org.testng.annotations.DataProvider;

public class UserData {

    @DataProvider(name = "userWithAge")
    public Object[][] data2() {
        return new Object[][]{
                {"age", "30"},
                {"age", "25"}
        };
    }

    @DataProvider(name = "userWithGender")
    public Object[][] dataWithGender() {
        return new Object[][]{
                {"gender", "male"},
                {"gender", "female"},
        };
    }


    @DataProvider(name = "userNegativeCases")
    public Object[][] dataNegative() {
        return new Object[][]{
                {"age", "-1", 400, "Age cannot be negative"},
                {"trigger", "500", 500,"Internal server error"},
                {"gender", "unknown", 422, "Gender must be male or female"},
        };
    }
}
