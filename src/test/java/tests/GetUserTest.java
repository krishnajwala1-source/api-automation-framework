package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import endppoints.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;


@Test
public class GetUserTest extends BaseTest {

    public void getProductsTest () {

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get(BASE_URL + Routes.getProducts);

        System.out.println("Status Code: " + response.getStatusCode());
        response.prettyPrint();

        Assert.assertEquals(response.getStatusCode(), 200);
        
   
      String title = response.jsonPath().getString("[0].title");
      int id = response.jsonPath().getInt("[0].id");
      double price = response.jsonPath().getDouble("[0].price");
      String category =	response.jsonPath().getString("[0].category");

      Assert.assertEquals(id, 1);
      Assert.assertNotNull(title);
      Assert.assertTrue(price > 0);
      
      System.out.println("First Product = " + title);
      System.out.println("First Product id = " + id);
      System.out.println("First Product price= " + price);
      System.out.println("Category = " + category);
      
    }
}