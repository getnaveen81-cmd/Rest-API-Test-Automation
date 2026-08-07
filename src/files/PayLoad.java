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
}
