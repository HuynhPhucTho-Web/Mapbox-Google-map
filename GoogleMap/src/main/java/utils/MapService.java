package utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MapService {

    private static final String MAPBOX_TOKEN = "YOUR_MAPBOX_TOKEN"; // Thay bằng token thật

    public static String getDirections(double startLng, double startLat, double endLng, double endLat) {
        try {
            String urlStr = String.format(
                    "https://api.mapbox.com/directions/v5/mapbox/driving/%f,%f;%f,%f?access_token=%s&geometries=geojson",
                    startLng, startLat, endLng, endLat, MAPBOX_TOKEN);

            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }

            in.close();
            con.disconnect();

            return content.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
