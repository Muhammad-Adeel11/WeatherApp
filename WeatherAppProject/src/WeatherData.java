abstract class WeatherData  {
   private String location;
   private double temperature;
   private String condition;
   private int humidity;
   private double windSpeed;
   private double precipitation;
   
   public WeatherData(String l, double t, String c, int h,double wS, double p) {
        this.location = l;
        this.temperature = t;
        this.condition = c;
        this.humidity = h;
        this.windSpeed = wS;
        this.precipitation = p;
    }  
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public double getTemperature() {
        return temperature;
    }
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    public String getCondition() {
        return condition;
    }
    public void setCondition(String condition) {
        this.condition = condition;
    }
    public int getHumidity() {
        return humidity;
    }
    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
    public double getWindSpeed() {
        return windSpeed;
    }
    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }
    public double getPrecipitation() {
        return precipitation;
    }
    public void setPrecipitation(double precipitation) {
        this.precipitation = precipitation;
    }
    abstract void display();
}
