package automation;

import files.PayLoad;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

/* 6. Verify if Sum of all Course prices matches with Purchase Amount*/

public class SumValidation {

    @Test
    public void sumOfCourses(){
        int sum = 0;
        JsonPath js = new JsonPath(PayLoad.coursePrice());
        int count = js.getInt("courses.size()");
        for(int i=0;i<count;i++){
            int prices = js.getInt("courses["+i+"].price");
            int copies = js.getInt("courses["+i+"].copies");
            int amount = prices * copies;
            String titles = js.getString("courses["+i+"].title");
            System.out.println(titles+" : "+amount);
            sum = sum+amount;
        }
        System.out.println("total Amount : "+ sum);
        int purchaseAmount =  js.getInt("dashboard.purchaseAmount");
        Assert.assertEquals(sum,purchaseAmount);
    }
}
