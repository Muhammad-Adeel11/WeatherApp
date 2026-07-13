class CityWeather extends WeatherEntity {
  private int touristRating;
  
  public CityWeather( String l, double t, String c, int h, double wS, 
    double p, String dOW, String tOD,int tR) {
      
    super(l, t, c, h, wS, p, dOW, tOD);
    this.touristRating = tR;
    }
  public int getTouristRating() {
      return touristRating;
    }
  public void setTouristRating(int touristRating) {
      this.touristRating = touristRating;
    }
}