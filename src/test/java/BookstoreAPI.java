import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static payload.BodyPayload.*;

public class BookstoreAPI {



    @Test
    public void getAllBooks() {

        RestAssured.baseURI = "https://demoqa.com";

        given().log().all()
                .when()
                .get("/BookStore/v1/Books")
                .then().log().all()
                .assertThat().statusCode(200);
    }


    @Test
    public void createUser() {

        RestAssured.baseURI = "https://demoqa.com";

        String response =
                given().log().all()
                        .header("Content-Type", "application/json")
                        .body(createUserPayload())
                        .when()
                        .post("/Account/v1/User")
                        .then().log().all()
                        .assertThat().statusCode(201)
                        .extract().response().asString();

        JsonPath js = new JsonPath(response);
        String userId = js.getString("userID");
        Assert.assertFalse(userId.isEmpty());
    }


    @Test
    public void generateToken() {

        RestAssured.baseURI = "https://demoqa.com";

        String response =
                given().log().all()
                        .header("Content-Type", "application/json")
                        .body(tokenPayload())
                        .when()
                        .post("/Account/v1/GenerateToken")
                        .then().log().all()
                        .assertThat().statusCode(200)
                        .extract().response().asString();

        JsonPath js = new JsonPath(response);
        String token = js.getString("token");
        Assert.assertFalse(token.isEmpty());
    }


    @Test
    public void authorizedUser() {

        RestAssured.baseURI = "https://demoqa.com";

        given().log().all()
                .header("Content-Type", "application/json")
                .body(tokenPayload())
                .when()
                .post("/Account/v1/Authorized")
                .then().log().all()
                .assertThat().statusCode(200);
    }



    @Test
    public void addBookToUser() {

        RestAssured.baseURI = "https://demoqa.com";

        String userResponse =
                given().log().all()
                        .header("Content-Type", "application/json")
                        .body(createUserPayload())
                        .post("/Account/v1/User")
                        .then().extract().response().asString();

        JsonPath js = new JsonPath(userResponse);
        String userId = js.getString("userID");


        String tokenResponse =
                given().log().all()
                        .header("Content-Type", "application/json")
                        .body(tokenPayload())
                        .post("/Account/v1/GenerateToken")
                        .then().extract().response().asString();

        js = new JsonPath(tokenResponse);
        String token = js.getString("token");


        String booksResponse =
                given().get("/BookStore/v1/Books")
                        .then().extract().response().asString();

        js = new JsonPath(booksResponse);
        String isbn = js.getString("books[0].isbn");


        given().log().all()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(addBookPayload(isbn).formatted(userId, isbn))
                .when()
                .post("/BookStore/v1/Books")
                .then().log().all()
                .assertThat().statusCode(201);
    }


    @Test
    public void getSingleBook() {

        RestAssured.baseURI = "https://demoqa.com";

        String response =
                given().log().all()
                        .when()
                        .get("/BookStore/v1/Books")
                        .then().extract().response().asString();


        JsonPath js = new JsonPath(response);

        String isbn = js.getString("books[0].isbn");

        given().log().all()
                .when()
                .get("/BookStore/v1/Book?ISBN=" + isbn)
                .then().log().all()
                .assertThat().statusCode(200);
    }



    @Test
    public void deleteAllBooks() {

        RestAssured.baseURI = "https://demoqa.com";

        String userResponse =
                given()
                        .header("Content-Type", "application/json")
                        .body(createUserPayload())
                        .post("/Account/v1/User")
                        .then().extract().response().asString();

        JsonPath js = new JsonPath(userResponse);
        String userId = js.getString("userID");


        String tokenResponse =
                given()
                        .header("Content-Type", "application/json")
                        .body(tokenPayload())
                        .post("/Account/v1/GenerateToken")
                        .then().extract().response().asString();

        js = new JsonPath(tokenResponse);
        String token = js.getString("token");


        given().log().all()
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/BookStore/v1/Books?UserId=" + userId)
                .then().log().all()
                .assertThat().statusCode(204);
    }


    @Test
    public void deleteUser() {

        RestAssured.baseURI = "https://demoqa.com";

        String userResponse =
                given()
                        .header("Content-Type", "application/json")
                        .body(createUserPayload())
                        .post("/Account/v1/User")
                        .then().extract().response().asString();

        JsonPath js = new JsonPath(userResponse);
        String userId = js.getString("userID");


        String tokenResponse =
                given()
                        .header("Content-Type", "application/json")
                        .body(tokenPayload())
                        .post("/Account/v1/GenerateToken")
                        .then().extract().response().asString();

        js = new JsonPath(tokenResponse);
        String token = js.getString("token");


        given().log().all()
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/Account/v1/User/" + userId)
                .then().log().all()
                .assertThat().statusCode(204);
    }
}
