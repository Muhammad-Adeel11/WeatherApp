🌤️ WeatherApp

A desktop Weather Information System built in Java using Swing/AWT for the GUI. The app displays weather details (temperature, humidity, condition, wind speed, precipitation, tourism rating, and more) for a set of predefined cities, retrieved by typing a city name into a simple search field.

This project was built as a practical exercise in Object-Oriented Programming (OOP) design using core Java — no external frameworks, no APIs, just a clean class hierarchy and Swing components.


📖 Overview

When launched, the app shows a short "Welcome / Loading" screen for a few seconds, then reveals the main interface: a text field to enter a city name and a "Show Weather" button. Typing a valid city name and clicking the button prints out that city's full weather report in a scrollable text area.


✨ Features


Simple, self-contained Swing desktop GUI (no internet connection or API key required)
Animated welcome/loading screen using javax.swing.Timer
City-based weather lookup (case-insensitive)
Displays temperature, humidity, condition, wind speed, precipitation, day of week, time of day, and a tourism rating
Graceful handling of unknown city names
Clean multi-level class hierarchy modeling real-world weather data



🛠️ Tech Stack

ComponentTechnologyLanguageJava (SE)GUI ToolkitSwing / AWT (JFrame, JPanel, JTextField, JTextArea, JButton, Timer)Build SystemApache Ant (via Apache NetBeans project structure)IDEApache NetBeans


📂 Project Structure

WeatherApp/
└── WeatherAppProject/
    ├── build.xml              # Ant build script (NetBeans-generated)
    ├── manifest.mf             # JAR manifest
    ├── nbproject/               # NetBeans project configuration
    ├── build/                   # Compiled output (classes)
    └── src/
        ├── WeatherApp.java      # Entry point (main method)
        ├── WeatherData.java     # Abstract base class
        ├── WeatherEntity.java   # Extends WeatherData
        ├── CityWeather.java     # Extends WeatherEntity
        └── WeatherGui.java      # Swing GUI, extends JFrame


🧱 Object-Oriented Design

The core of this project is its class hierarchy, which models weather data through progressively more specific layers:

WeatherData (abstract)
      │
      ▼
WeatherEntity
      │
      ▼
CityWeather

1. Encapsulation

Every class keeps its fields private and exposes controlled access through public getters and setters.

javaabstract class WeatherData {
   private String location;
   private double temperature;
   private String condition;
   private int humidity;
   private double windSpeed;
   private double precipitation;

   public String getLocation() { return location; }
   public void setLocation(String location) { this.location = location; }
   // ...additional getters/setters
}

2. Abstraction

WeatherData is declared abstract and defines an abstract display() method — it establishes a contract that any concrete weather class must fulfill, without dictating how it should be displayed.

javaabstract class WeatherData {
    // shared fields + getters/setters
    abstract void display();
}

3. Inheritance

The hierarchy runs three levels deep:


WeatherEntity extends WeatherData — adds daysOfWeek and timeOfDay, and calls the parent constructor via super(...).
CityWeather extends WeatherEntity — adds a touristRating field on top of everything inherited from WeatherEntity and WeatherData.
WeatherGui extends JFrame — the GUI class itself inherits from Swing's JFrame to get windowing behavior for free.


javaclass WeatherEntity extends WeatherData {
    private String daysOfWeek;
    private String timeOfDay;

    public WeatherEntity(String l, double t, String c, int h,
        double wS, double p, String dOW, String tOD) {
        super(l, t, c, h, wS, p);
        this.daysOfWeek = dOW;
        this.timeOfDay = tOD;
    }
    // getters/setters
}

class CityWeather extends WeatherEntity {
    private int touristRating;

    public CityWeather(String l, double t, String c, int h, double wS,
        double p, String dOW, String tOD, int tR) {
        super(l, t, c, h, wS, p, dOW, tOD);
        this.touristRating = tR;
    }
    // getters/setters
}

4. Polymorphism

WeatherEntity overrides the abstract display() method inherited from WeatherData, satisfying the parent's contract with its own implementation — a textbook case of method overriding.

java@Override
public void display() {
    // WeatherEntity's own implementation
}

Every CityWeather object can also be referred to and stored through its parent type, WeatherData, which is exactly what happens in WeatherApp.java:

javaArrayList<WeatherData> cityWeatherList = new ArrayList<>();
cityWeatherList.add(new CityWeather("Lahore", 25.0, "Clear", 60, 10.0, 5.0, "Monday", "Morning", 50));

This is runtime polymorphism through a common supertype reference — the list doesn't need to know it's holding CityWeather objects; it just knows they're all WeatherData.


Note on interfaces: this project does not currently declare or implement any Java interface. All shared behavior is expressed through the abstract WeatherData class instead. If you'd like to add interfaces to round out the OOP demonstration, see Future Enhancements below for a concrete suggestion.

🚀 Getting Started

Prerequisites

Java Development Kit (JDK) 8 or later
Apache NetBeans (recommended, since the project includes NetBeans/Ant project files) — or any IDE/CLI that can compile plain Java + Swing

Run via NetBeans

Clone the repository:

bash   git clone https://github.com/Muhammad-Adeel11/WeatherApp.git

Open Apache NetBeans → File → Open Project → select the WeatherAppProject folder.
Right-click the project → Run.

Run via command line

bashcd WeatherApp/WeatherAppProject/src
javac *.java
java WeatherApp

Try it out

Once the GUI loads, enter one of the following city names into the text field and click Show Weather:

Lahore
Abbottabad
Islamabad
Peshawar
Karachi


🔭 Future Enhancements

Introduce an interface, e.g. Displayable with a display() contract, and have WeatherData implement it instead of (or alongside) using an abstract method — this would round out all four core OOP pillars explicitly, including interfaces.
Connect to a live weather API (e.g. OpenWeatherMap) instead of hardcoded city data.
Add input validation and autocomplete for the city search field.
Persist weather history using a simple file or database.
Add unit tests for the model classes (WeatherData, WeatherEntity, CityWeather).

👤 Author

Muhammad Adeel
GitHub: @Muhammad-Adeel11
