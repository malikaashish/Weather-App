package MyPackage;

public class HourlyForecast {
    
    private String time;        
    private int temperature;    
    private String iconUrl;     // URL of weather icon
    
    // Getter and Setter for time
    public String getTime() {
        return time;
    }
    
    public void setTime(String time) {
        this.time = time;
    }
    
    // Getter and Setter for temperature
    public int getTemperature() {
        return temperature;
    }
    
    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }
    
    // Getter and Setter for iconUrl
    public String getIconUrl() {
        return iconUrl;
    }
    
    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }
}