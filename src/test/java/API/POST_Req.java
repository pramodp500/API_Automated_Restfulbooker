package API;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class POST_Req {

    @Test
    void testPojo(){

        // Create booking dates
        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        dates.setCheckout("2019-01-01");

        // Create main object
        Pojo data = new Pojo();
        data.setFirstname("Stalin");
        data.setLastname("Steven");
        data.setTotalprice(123);        // ✅ correct
        data.setDepositpaid(true);      // ✅ correct
        data.setBookingdates(dates);    // ✅ nested object
        data.setAdditionalneeds("Breakfast");

        given()
                .contentType("application/json")
                .body(data)
                .when()
                .post("https://restful-booker.herokuapp.com/booking")
                .then()
                .statusCode(200)
                .log().all();
    }
}