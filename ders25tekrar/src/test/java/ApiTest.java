import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

public class ApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @Test
    public void testGetSinglePet(){
//1.GIVEN: Ön koşulları (Based URL) belirle:
        RestAssured.baseURI = "https://petstore.swagger.io/";

        //2.WHEN: İsteği Gönder:
        Response response = RestAssured.given()//istek yapılandırmasını başlat
                .when()
                .get("/pet/100"); //GET metodu ile endpoint'i gönder--100. peti bana getir

        //3.THEN: Yanıtı kontrol et ve doğrula
        response.then()
                .statusCode(200) //Yanıt kodu 200 olmalı
                .body("id", equalTo(100))//JSON body'sindeki id 100 olmalı
                .body("status",equalTo("available"))
                .body("name", equalTo("doggie"));//JSON body'sindeki name "doggie" olmalı

       String petName=response.jsonPath().get("name");

     assert petName.equals("doggie");

        System.out.println("TEST BAŞARILI");


    }
}
