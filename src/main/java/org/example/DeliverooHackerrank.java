//package org.example;
//
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.util.Map;
//
//public class DeliverooHackerrank {
//    public static String bestRestaurant(String city, int cost) throws IOException {
//        String apiUrl = "https://jsonmock.hackerrank.com/api/food_outlets?city={city}&page={page}";
//        int currentPage = 1;
//        int totalPage = 1;
//
//        String bestRestrauntName = "";
//        double highestRating = -1;
//        int lowestCost = Integer.MAX_VALUE;
//        while(currentPage<=totalPage){
//            URL url = new URL(apiUrl+currentPage);
//            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//            connection.setRequestMethod("GET");
//
//            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//            StringBuilder response = new StringBuilder();
//            String line;
//            while((line = in.readLine())!=null){
//                response.append(line);
//            }
//            in.close();
//
//            Map<String,Object> responseMap = gson.fromJson(response.toString(), new TypeToken<Map<String,Object>>() {}.getType());
//            totalPage = (int)responseMap.get("total_pages");
//        }
//}
