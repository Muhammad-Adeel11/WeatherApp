 class WeatherEntity extends WeatherData {
    private String daysOfWeek;
    private String timeOfDay;
    public WeatherEntity(String l, double t, String c, int h,
    double wS, double p,String dOW, String tOD) {
        
        super(l, t, c, h, wS, p);
        this.daysOfWeek=dOW;
        this.timeOfDay=tOD;
    }
    public String getDaysOfWeek() {
        return daysOfWeek;
    }
    public void setDaysOfWeek(String daysOfWeek) {
        this.daysOfWeek = daysOfWeek;
    }
    public String getTimeOfDay() {
        return timeOfDay;
    }
    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }
    @Override
    public void display() {
    }
}