package files;

public class PayLoad {

  public static String addPlace() {
	  return "{\r\n"
	  		+ "    \"location\": {\r\n"
	  		+ "        \"lat\": -38.383494,\r\n"
	  		+ "        \"lng\": 33.427362\r\n"
	  		+ "    },\r\n"
	  		+ "    \"accuracy\": 50,\r\n"
	  		+ "    \"name\": \"Rahul Shetty academy\",\r\n"
	  		+ "    \"phone_number\": \"(+91) 983 893 3937\",\r\n"
	  		+ "    \"address\": \"70 Summer walk, USA\",\r\n"
	  		+ "    \"types\": [\r\n"
	  		+ "        \"shoe park\",\r\n"
	  		+ "        \"shop\"\r\n"
	  		+ "    ],\r\n"
	  		+ "    \"website\": \"http://rahulshettyacademy.com\",\r\n"
	  		+ "    \"language\": \"French-IN\"\r\n"
	  		+ "}";
  }
  
  public static String updatePlace(String placeId,String address) {
	    return "{\n" +
	           "\"place_id\":\"" + placeId + "\",\n" +
	           "\"address\":\""+address+"\",\n" +
	           "\"key\":\"qaclick123\"\n" +
	           "}";
	}
    public static String coursePrice(){
      return "{\n" +
              "\"dashboard\": {\n" +
              "\"purchaseAmount\": 1162,\n" +
              "\"website\": \"rahulshettyacademy.com\"\n" +
              "},\n" +
              "\"courses\": [\n" +
              "{\n" +
              "\"title\": \"Selenium Python\",\n" +
              "\"price\": 50,\n" +
              "\"copies\": 6\n" +
              "},\n" +
              "{\n" +
              "\"title\": \"Cypress\",\n" +
              "\"price\": 40,\n" +
              "\"copies\": 4\n" +
              "},\n" +
              "{\n" +
              "\"title\": \"RPA\",\n" +
              "\"price\": 45,\n" +
              "\"copies\": 10\n" +
              "},\n" +
              "{\n" +
              "\"title\": \"Appium\",\n" +
              "\"price\": 36,\n" +
              "\"copies\": 7\n" +
              "}\n" +
              "]\n" +
              "}\n" +
              "\n";
    }

    public static String addBook(String isbn, String aisle){
      String payLoad ="{\n" +
              "  \"name\": \"Learn Appium Automation with Java\",\n" +
              "  \"isbn\": \""+isbn+"\",\n" +
              "  \"aisle\": \""+aisle+"\",\n" +
              "  \"author\": \"John foe\"\n" +
              "}";
      return payLoad;
    }

    public  static String deleteBook(String id){
      String payLoad = "{\n" +
              "  \"ID\": \""+id+"\"\n" +
              "}";
      return payLoad;
    }
}
