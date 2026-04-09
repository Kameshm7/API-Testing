package automation.exercise;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateAccount {

    public static void main(String[] args) {

        RestAssured
        .given()
        .contentType(ContentType.URLENC)
        .formParam("name","kamesh")
        .formParam("email","kamesh@test.com")
        .formParam("password","kamesh@123")
        .formParam("title","Mr")
        .formParam("birth_date","10")
        .formParam("birth_month","05")
        .formParam("birth_year","2000")
        .formParam("firstname","kamesh")
        .formParam("lastname","m")
        .formParam("company","TestCompany")
        .formParam("address1","Anna Salai")
        .formParam("address2","Near Anna Salai")
        .formParam("country","India")
        .formParam("zipcode","600002")
        .formParam("state","Tamilnadu")
        .formParam("city","Chennai")
        .formParam("mobile_number","8072994231")

        .when()
        .post("https://automationexercise.com/api/createAccount")

        .then()
        .log().all();
    }
}