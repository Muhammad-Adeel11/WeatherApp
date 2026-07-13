import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

class WeatherGui extends JFrame {
    JTextArea weatherTextArea = new JTextArea();
    JTextField cityTextField = new JTextField(13);
    JButton displayButton = new JButton("Show Weather");
    ArrayList<WeatherData> cityWeatherList = new ArrayList<>();

    WeatherGui(ArrayList<WeatherData> cityWeatherList) {
        this.cityWeatherList = cityWeatherList;
        setTitle("Weather Information");
        setSize(600, 400);
        setBackground(Color.ORANGE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel welcomeLabel = new JLabel("Welcome to WeatherApp");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel loadingPanel = new JPanel();
        loadingPanel.add(new JLabel("Loading..."));
        loadingPanel.setBackground(Color.ORANGE);
        add(loadingPanel, BorderLayout.CENTER);

        Timer timer = new Timer(1000, new ActionListener() {
            int seconds = 3; 
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds--;
                if (seconds == 0) {
                    remove(welcomeLabel);
                    remove(loadingPanel);
                    showMainContent();
                }
            }
        });
        timer.start();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showMainContent() {
    displayButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        display();
    }
});
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("Enter city name: "));
        panel.add(cityTextField);
        panel.add(displayButton);
        panel.setSize(150, 100);
        panel.setBackground(Color.ORANGE);
        add(panel, BorderLayout.NORTH);
        
        weatherTextArea.setFont(new Font("Arial", Font.BOLD, 14));
        weatherTextArea.setForeground(Color.WHITE);
        weatherTextArea.setBackground(Color.DARK_GRAY);
        weatherTextArea.setEditable(false);
        
        displayButton.setBackground(Color.darkGray);
        displayButton.setFont(new Font("Arial", Font.BOLD, 14));
        displayButton.setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(weatherTextArea);
        add(scrollPane, BorderLayout.CENTER);
    }
   
    public void display(){
        String cityName = cityTextField.getText();
        boolean cityFound = false ;
        for (WeatherData cityWeather : cityWeatherList) {
            CityWeather WeatherInfo = (CityWeather) cityWeather;
            if (WeatherInfo.getLocation().equalsIgnoreCase(cityName)) {
            weatherTextArea.append("  Weather in " + WeatherInfo.getLocation() + " is:\n\n");
            weatherTextArea.append("  Temperature: " + WeatherInfo.getTemperature() + "°C\n");
            weatherTextArea.append("  Humidity: " + WeatherInfo.getHumidity() + "%\n");
            weatherTextArea.append("  Condition: " + WeatherInfo.getCondition() + "\n");
            weatherTextArea.append("  Wind Speed: " + WeatherInfo.getWindSpeed() + " km/h\n");
            weatherTextArea.append("  Precipitation: " + WeatherInfo.getPrecipitation() + " mm\n");
            weatherTextArea.append("  Days of the Week: " + WeatherInfo.getDaysOfWeek() + "\n");
            weatherTextArea.append("  Time of Day: " + WeatherInfo.getTimeOfDay() + "\n");
            weatherTextArea.append("  TourismRating: " + WeatherInfo.getTouristRating() + "\n\n");
            cityFound = true;
            }
        }
        if (cityFound==false) {
            weatherTextArea.setText("  Weather information not available for " + cityName);}
    }
}