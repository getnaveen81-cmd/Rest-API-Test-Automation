package automation;

import files.PayLoad;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.util.List;

public class ComplexJsonParse {

    public static void main(String[] args) {


        JsonPath js = new JsonPath(PayLoad.coursePrice());

        /* 1. Print No of courses returned by API */

        int count = js.getInt("courses.size()");
        System.out.println(count);

        /* 2.Print Purchase Amount*/
        int totalAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println(totalAmount);

        /* 3. Print Title of the first course*/
        String titleFirstCourse = js.getString("courses[0].title");
        System.out.println(titleFirstCourse);

        /* 4. Print All course titles and their respective Prices*/
        for(int i=0;i<count;i++){
            System.out.println(js.getString("courses["+i+"].title"));
            System.out.println(js.getInt("courses["+i+"].price"));
        }

        /* 5. Print no of copies sold by RPA Course*/
        System.out.println("Print no of copies sold by RPA Course");
        for(int i=0;i<count;i++){
            if(js.getString("courses["+i+"].title").equalsIgnoreCase("RPA")){
                int copies = js.getInt("courses["+i+"].copies");
                System.out.println(copies);
                break;
            }
        }


    }
}
