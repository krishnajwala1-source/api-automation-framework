package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import endppoints.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteProductTest extends BaseTest {

    @Test
    public void deleteProductTest() {

        Response response =
                RestAssured
                        .given()
                        .when()
                        .delete(BASE_URL + Routes.deleteProduct);

        response.prettyPrint();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

}
