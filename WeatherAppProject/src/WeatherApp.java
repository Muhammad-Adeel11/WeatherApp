import java.util.ArrayList;
public class WeatherApp {
  public static void main(String[] args) {

ArrayList<WeatherData> cityWeatherList = new ArrayList<>();

CityWeather Weather1 = new CityWeather("Lahore", 25.0, "Clear", 60, 
 10.0, 5.0, "Monday","Morning",50);
CityWeather Weather2 = new CityWeather("Abbottabad", 15.0, "Sunny", 70, 
 15.0, 2.0,"Sunday","Evening",60);
CityWeather Weather3 = new CityWeather("Islamabad", 20.0, "Cloudy", 30, 
 34.0, 6.0,"Satureday","Afternoon",60);
CityWeather Weather4 = new CityWeather("Peshawar", 15.0, "Partly Cloudy", 45, 
 24.0, 3.0,"Friday","Night",60);
CityWeather Weather5 = new CityWeather("Karachi", 10.0, "Rainy", 65, 
 31.0, 7.0,"Tuesday","Night",60);

cityWeatherList.add(Weather1);
cityWeatherList.add(Weather2);
cityWeatherList.add(Weather3);
cityWeatherList.add(Weather4);
cityWeatherList.add(Weather5);
        
WeatherGui g =new WeatherGui(cityWeatherList); 
    }
}