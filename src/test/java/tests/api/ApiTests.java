package tests.api;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

@Epic("API Tests")
@Feature("Core API Functionality")
public class ApiTests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://automationexercise.com/api";
    }

    @Test(description = "API 1: Get All Products List")
    public void getAllProducts() {
        given().get("/productsList").then().statusCode(200);
    }

    @Test(description = "API 2: POST To All Products List")
    public void postAllProducts() {
        given().post("/productsList")
                .then().statusCode(200)
                .contentType(ContentType.HTML) // The site incorrectly claims it's HTML
                .body(containsString("not supported"));
    }

    @Test(description = "API 3: Get All Brands List")
    public void getAllBrands() {
        given().get("/brandsList").then().statusCode(200);
    }

    @Test(description = "API 4: PUT To All Brands List")
    public void putBrandsList() {
        given().put("/brandsList")
                .then().statusCode(200)
                .body(containsString("not supported"));
    }

    @Test(description = "API 5: POST To Search Product")
    public void searchProduct() {
        given().formParam("search_product", "tshirt")
                .post("/searchProduct").then().statusCode(200);
    }

    @Test(description = "API 8: POST To Verify Login without email parameter")
    public void verifyLoginNoEmail() {
        given().formParam("password", "12345")
                .post("/verifyLogin")
                .then().statusCode(200)
                .body(containsString("missing"));
    }

    @Test(description = "API 9: DELETE To Verify Login")
    public void deleteVerifyLogin() {
        given().delete("/verifyLogin")
                .then().statusCode(200)
                .body(containsString("not supported"));
    }

    @Test(description = "API 10: POST To Verify Login with invalid details")
    public void postVerifyLoginInvalid() {
        given().formParam("email", "invalid@user.com")
                .formParam("password", "wrongpass")
                .post("/verifyLogin")
                .then().statusCode(200)
                .body(containsString("not found"));
    }

    @Test(description = "API 12: DELETE METHOD To Delete User Account")
    public void deleteAccount() {
        given().formParam("email", "test@test.com")
                .formParam("password", "test")
                .delete("/deleteAccount").then().statusCode(200);
    }

    @Test(description = "API 14: GET user account detail by email")
    public void getUserDetailByEmail() {
        given().queryParam("email", "test@test.com")
                .get("/getUserDetailByEmail").then().statusCode(200);
    }
}