package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import endppoints.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;

@Test
public class GetSingleProductTest extends BaseTest {
	
	 @Test
	    public void getSingleProductTest() {

    Response response =
            RestAssured
                    .given()
                    .when()
                    .get(BASE_URL + Routes.getSingleProduct);

    Assert.assertEquals(response.getStatusCode(), 200);

    String title =
            response.jsonPath().getString("title");

    System.out.println("Product = " + title);
}

}
