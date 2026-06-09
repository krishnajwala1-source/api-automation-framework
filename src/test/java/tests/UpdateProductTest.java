package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import endppoints.Routes;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Product;

public class UpdateProductTest  extends BaseTest {

    @Test
    public void updateProductTest() {

        Product product = new Product();

        product.setId(1);
        product.setTitle("Krishna Updated QA Book");
        product.setPrice(199.99);
        product.setDescription("Updated API Automation Learning");
        product.setImage("https://i.pravatar.cc");
        product.setCategory("education");

        Response response =
                RestAssured
                        .given()
                        .contentType(ContentType.JSON)
                        .body(product)
                        .when()
                        .put(BASE_URL + Routes.updateProduct);

        response.prettyPrint();

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getString("title"),
                "Krishna Updated QA Book");
    }
} 


