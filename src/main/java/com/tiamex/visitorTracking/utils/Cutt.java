package com.tiamex.visitorTracking.utils;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/** @author cerimice **/
public class Cutt{
    private static final String API_KEY = "846d7536a93662abae79994f37b772ff8d4bb";
    
    public static String generateCuttLink(String link, String name) throws Exception{
        try{
            URL url = new URL("https://cutt.ly/api/api.php?key=" + API_KEY + "&short=" + link + "&name=" + name);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() != 200){
                throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
            }
            
            String output = "";
            String dts;
            BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
            while((dts = br.readLine()) != null){output += dts;}
            conn.disconnect();
            
            Gson g = new Gson();
            CuttyUrlData cuttyUrlData = g.fromJson(output,CuttyUrlData.class);
            return cuttyUrlData.getUrl().getShortLink();
        }catch(MalformedURLException ex){
            throw ex;
        }catch(IOException ex){
            throw ex;
        }
    }
    
    public static void main(String[] args) throws Exception{
        String link = "http://tiamex.ddns.net/cursos";
        String name = "sendQR8";
        String shortLink = Cutt.generateCuttLink(link,name);
        
        System.out.println("==>"+shortLink+"<==");
    }
    
    
    /*{
        "url":{
            "status":7,
            "fullLink":"http:\/\/tiamex.ddns.net\/sitios\/comeii",
            "date":"2021-04-15",
            "shortLink":"https:\/\/cutt.ly\/sendQR4",
            "title":"404 Not Found"
        }
    }
    */
}
