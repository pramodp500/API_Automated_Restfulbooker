package API;


import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class Get_Req {
    @Test
    public void getbookings(){
        given()

                .when()
                .get("https://restful-booker.herokuapp.com/booking")

                .then()
                .statusCode(200)
                .log().all();


    }
    @Test
    void Createbookings(){

        HashMap hm = new HashMap();
        hm.put("firstname","Jack");
        hm.put("lastname","Steve");
        hm.put("totalprice", 121);
        hm.put("depositpaid", true);


HashMap bookingDates = new HashMap();
        bookingDates.put("checkin" , "2018-01-01" );
        bookingDates.put("checkout" , "2019-01-01");
        hm.put("bookingdates", bookingDates);


        hm.put("additionalneeds","Breakfast");


        given()
                .contentType("application/json")
                .body(hm)

                .when()
                .post("https://restful-booker.herokuapp.com/booking")

                .then()
                .statusCode(200)
                .log().all();

    }
}
