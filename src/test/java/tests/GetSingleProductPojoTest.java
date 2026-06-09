package tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import endppoints.Routes;
import io.restassured.RestAssured;
import payloads.Product;

public class GetSingleProductPojoTest extends BaseTest {

    @Test
    public void getSingleProductPojoTest() {

        Product product =
                RestAssured
                        .given()
                        .when()                        
                        .get(BASE_URL + Routes.getSingleProduct)
                        .as(Product.class);

        System.out.println(product.getTitle());

        Assert.assertNotNull(product.getTitle());
    }
}
