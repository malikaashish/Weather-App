package MyPackage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    // OpenWeatherMap API Key
    private String apiKey = "7c7d6b5ed5a2fdec0b142cf84dfa9445";

    // Handle GET request - just show the page
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    // Handle POST request - when user searches for a city
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Getting city name from form
        String city = request.getParameter("city");
        
        // Validating input
        if (city == null || city.trim().isEmpty()) {
            request.setAttribute("error", "Please enter a city name");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        
        city = city.trim();
        
        try {
            // Fetching Current Weather
            String currentWeatherUrl = "https://api.openweathermap.org/data/2.5/weather?q=" 
                    + city + "&appid=" + apiKey + "&units=metric";
            
            String currentResponse = fetchDataFromApi(currentWeatherUrl);
            
            if (currentResponse == null) {
                request.setAttribute("error", "City not found!");
                request.getRequestDispatcher("index.jsp").forward(request, response);
                return;
            }
            
            // Parse Current Weather JSON
            parseCurrentWeather(currentResponse, request, city);
            
            // Fetch 7-Day Forecast
            String forecastUrl = "https://api.openweathermap.org/data/2.5/forecast?q=" 
                    + city + "&appid=" + apiKey + "&units=metric";
            
            String forecastResponse = fetchDataFromApi(forecastUrl);
            
            if (forecastResponse != null) {
                // Parse Forecast Data
                parseHourlyForecast(forecastResponse, request);
                parseDailyForecast(forecastResponse, request);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
        }
        
        // Forward to JSP
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    // Method to fetch data from API
    private String fetchDataFromApi(String apiUrl) {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            
            // Check if response is OK (200)
            if (connection.getResponseCode() != 200) {
                return null;
            }
            
            // Read the response
            InputStreamReader reader = new InputStreamReader(connection.getInputStream());
            Scanner scanner = new Scanner(reader);
            StringBuilder response = new StringBuilder();
            
            while (scanner.hasNext()) {
                response.append(scanner.nextLine());
            }
            
            scanner.close();
            connection.disconnect();
            
            return response.toString();
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Method to parse current weather data
    private void parseCurrentWeather(String jsonResponse, HttpServletRequest request, String city) {
        
        // Create Gson object to parse JSON
        Gson gson = new Gson();
        JsonObject json = gson.fromJson(jsonResponse, JsonObject.class);
        
        // Get nested objects
        JsonObject main = json.getAsJsonObject("main");
        JsonObject wind = json.getAsJsonObject("wind");
        JsonObject sys = json.getAsJsonObject("sys");
        JsonArray weatherArray = json.getAsJsonArray("weather");
        JsonObject weather = weatherArray.get(0).getAsJsonObject();
        
        // Extract data
        int temperature = (int) Math.round(main.get("temp").getAsDouble());
        int humidity = main.get("humidity").getAsInt();
        int pressure = main.get("pressure").getAsInt();
        double windSpeed = wind.get("speed").getAsDouble() * 3.6; // Convert m/s to km/h
        int visibility = json.get("visibility").getAsInt() / 1000; // Convert m to km
        String country = sys.get("country").getAsString();
        String weatherCondition = weather.get("main").getAsString();
        String description = weather.get("description").getAsString();
        
        // Format date
        long timestamp = json.get("dt").getAsLong() * 1000;
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMM d, yyyy | h:mm a");
        String date = dateFormat.format(new Date(timestamp));
        
        // Get weather icon URL
        String iconUrl = getIconUrl(weatherCondition);
        
        // Set attributes to send to JSP
        request.setAttribute("city", city);
        request.setAttribute("country", country);
        request.setAttribute("temperature", temperature);
        request.setAttribute("humidity", humidity);
        request.setAttribute("pressure", pressure);
        request.setAttribute("windSpeed", String.format("%.1f", windSpeed));
        request.setAttribute("visibility", visibility);
        request.setAttribute("description", description);
        request.setAttribute("date", date);
        request.setAttribute("iconUrl", iconUrl);
    }

    // Method to parse hourly forecast
    private void parseHourlyForecast(String jsonResponse, HttpServletRequest request) {
        
        Gson gson = new Gson();
        JsonObject json = gson.fromJson(jsonResponse, JsonObject.class);
        JsonArray list = json.getAsJsonArray("list");
        
        List<HourlyForecast> hourlyList = new ArrayList<>();
        SimpleDateFormat timeFormat = new SimpleDateFormat("h a"); // e.g., "3 PM"
        
        // Getting first 8 entries (24 hours - 3 hour intervals)
        for (int i = 0; i < Math.min(8, list.size()); i++) {
            JsonObject item = list.get(i).getAsJsonObject();
            JsonObject main = item.getAsJsonObject("main");
            JsonArray weatherArray = item.getAsJsonArray("weather");
            JsonObject weather = weatherArray.get(0).getAsJsonObject();
            
            // Create HourlyForecast object
            HourlyForecast hf = new HourlyForecast();
            
            // Set time
            long timestamp = item.get("dt").getAsLong() * 1000;
            hf.setTime(timeFormat.format(new Date(timestamp)));
            
            // Set temperature
            hf.setTemperature((int) Math.round(main.get("temp").getAsDouble()));
            
            // Set icon
            String condition = weather.get("main").getAsString();
            hf.setIconUrl(getIconUrl(condition));
            
            hourlyList.add(hf);
        }
        
        request.setAttribute("hourlyForecast", hourlyList);
    }

    // Method to parse daily forecast
    private void parseDailyForecast(String jsonResponse, HttpServletRequest request) {
        
        Gson gson = new Gson();
        JsonObject json = gson.fromJson(jsonResponse, JsonObject.class);
        JsonArray list = json.getAsJsonArray("list");
        
        List<DailyForecast> dailyList = new ArrayList<>();
        SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE"); // e.g., "Monday"
        SimpleDateFormat dateKeyFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        String lastDate = "";
        
        for (int i = 0; i < list.size(); i++) {
            JsonObject item = list.get(i).getAsJsonObject();
            
            long timestamp = item.get("dt").getAsLong() * 1000;
            String currentDate = dateKeyFormat.format(new Date(timestamp));
            
            // Only take one entry per day (skip if same date)
            if (currentDate.equals(lastDate)) {
                continue;
            }
            lastDate = currentDate;
            
            JsonObject main = item.getAsJsonObject("main");
            JsonArray weatherArray = item.getAsJsonArray("weather");
            JsonObject weather = weatherArray.get(0).getAsJsonObject();
            
            // Create DailyForecast object
            DailyForecast df = new DailyForecast();
            
            df.setDayName(dayFormat.format(new Date(timestamp)));
            df.setTempMax((int) Math.round(main.get("temp_max").getAsDouble()));
            df.setTempMin((int) Math.round(main.get("temp_min").getAsDouble()));
            df.setDescription(weather.get("description").getAsString());
            df.setIconUrl(getIconUrl(weather.get("main").getAsString()));
            
            dailyList.add(df);
            
            // Stop after 7 days
            if (dailyList.size() >= 5) {
                break;
            }
        }
        
        request.setAttribute("dailyForecast", dailyList);
    }

    // Helper method to get weather icon URL based on condition
    private String getIconUrl(String condition) {
        switch (condition) {
            case "Clear":
                return "https://cdn-icons-png.flaticon.com/512/869/869869.png";
            case "Clouds":
                return "https://cdn-icons-png.flaticon.com/512/414/414825.png";
            case "Rain":
            case "Drizzle":
                return "https://cdn-icons-png.flaticon.com/512/3351/3351979.png";
            case "Thunderstorm":
                return "https://cdn-icons-png.flaticon.com/512/1146/1146860.png";
            case "Snow":
                return "https://cdn-icons-png.flaticon.com/512/642/642102.png";
            case "Mist":
            case "Fog":
            case "Haze":
                return "https://cdn-icons-png.flaticon.com/512/1197/1197102.png";
            default:
                return "https://cdn-icons-png.flaticon.com/512/1163/1163661.png";
        }
    }
}