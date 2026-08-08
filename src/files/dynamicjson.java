package files;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dynamicjson {

    @Test(dataProvider = "BooksData" )
    public void addBook(String isbn, String aisle){
        RestAssured.baseURI = "http://216.10.245.166";
        String resp = given().header("Content-Type","application/json")
                .body(PayLoad.addBook(isbn,aisle))
                .when().post("/Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = ReUsableMethods.rawToJson(resp);
        String Id = js.get("ID");
        System.out.println(Id);

    }

    @Test(dataProvider = "BooksData")
    public void deleteBook(String isbn, String aisle){
        RestAssured.baseURI = "http://216.10.245.166";
        given().log().all().header("Content-Type","application/json")
                .body(PayLoad.deleteBook(isbn+aisle))
                .when().delete("/Library/DeleteBook.php")
                .then().log().all().assertThat().statusCode(200)
                .body("msg",equalTo("book is successfully deleted"));
    }

    @DataProvider(name = "BooksData")
    public Object[][] getData(){
        return  new Object[][] {{"mjjj","2434"},{"jhxsl","993"},{"mxjs","926"}};
    }
}
