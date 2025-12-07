package MyPackage;

public class DailyForecast {
    
    private String dayName;     
    private int tempMax;        
    private int tempMin;        
    private String description;
    private String iconUrl;     // URL of weather icon
    
    // Getter and Setter for dayName
    public String getDayName() {
        return dayName;
    }
    
    public void setDayName(String dayName) {
        this.dayName = dayName;
    }
    
    // Getter and Setter for tempMax
    public int getTempMax() {
        return tempMax;
    }
    
    public void setTempMax(int tempMax) {
        this.tempMax = tempMax;
    }
    
    // Getter and Setter for tempMin
    public int getTempMin() {
        return tempMin;
    }
    
    public void setTempMin(int tempMin) {
        this.tempMin = tempMin;
    }
    
    // Getter and Setter for description
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    // Getter and Setter for iconUrl
    public String getIconUrl() {
        return iconUrl;
    }
    
    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }
}