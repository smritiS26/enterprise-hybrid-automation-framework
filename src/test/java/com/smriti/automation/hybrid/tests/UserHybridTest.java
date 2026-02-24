package com.smriti.automation.hybrid.tests;

import com.smriti.automation.api.client.ApiClient;
import com.smriti.automation.core.Base.BaseTest;
import com.smriti.automation.ui.pages.LoginPage;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class UserHybridTest extends BaseTest {

    @Test
    public void verifyUserCreatedViaApiAndValidatedInUi() {

        // Step 1: Create User via API
        Response response = ApiClient.request()
                .body("{\"name\":\"Smriti\",\"job\":\"QA\"}")
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), 201);

        // Step 2: Login via UI
        LoginPage loginPage = new LoginPage();
        loginPage.login("john", "demo");

        // Step 3: Add UI validation here
    }
}