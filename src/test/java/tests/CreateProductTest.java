package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Product;


public class CreateProductTest extends BaseTest {
	
	
	@Test
    public void createProductTest() {

		Product product = new Product();
		
		product.setId(27);
	    product.setTitle("Krishna QA Book");
	    product.setPrice(99.99);
	    product.setDescription("API Automation Learning");
	    product.setImage("https://i.pravatar.cc");
	    product.setCategory("education");

Response response =
RestAssured
        .given()
        .contentType(ContentType.JSON)
        .body(product)
        .when()
        .post(BASE_URL + "/products");

/*if we want to util function (requestspecbuilderutil we can use 
 * 
 *  .spec(RequestSpecBuilderUtil.getRequestSpec())
 *  insteat of 
 *  .contentType(ContentType.JSON)
 */


response.prettyPrint();

Assert.assertEquals(response.getStatusCode(), 201);

String title =
response.jsonPath().getString("title");

Assert.assertEquals(title, "Krishna QA Book");

int id = response.jsonPath().getInt("id");
System.out.println("Created Product ID = " + id);

String category = response.jsonPath().getString("category");
System.out.println("Category = " + category);
}
}


