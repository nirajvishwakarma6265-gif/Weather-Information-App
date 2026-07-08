import java.util.Scanner;

/*
 * ===========================================================
 *  MINI PROJECT : WEATHER INFORMATION APP
 * ===========================================================
 * Concepts used   : Strings, Methods, Conditional Statements
 * Description     : A simple console-based Java application
 *                    that displays weather details (temperature
 *                    & humidity) for a searched city, and gives
 *                    a simple human-readable weather summary.
 *
 * Features:
 *  - Display weather details
 *  - Show temperature information
 *  - Display humidity levels
 *  - City search feature
 *  - Basic string operations (trim, toLowerCase, equalsIgnoreCase)
 *  - Simple menu-driven console interface
 * ===========================================================
 */
public class WeatherInformationApp {

    // ---------- Predefined city data (acts like a mini database) ----------
    static String[] cities = { "Mumbai", "Delhi", "Bangalore", "Chennai", "Kolkata", "Pune" };
    static double[] temperatures = { 32.5, 38.0, 24.0, 30.5, 29.0, 26.5 }; // in Celsius
    static int[] humidityLevels = { 78, 40, 55, 82, 88, 60 };             // in %

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("=======================================");
        System.out.println("      WEATHER INFORMATION APP");
        System.out.println("=======================================");

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    searchCityWeather(sc);
                    break;
                case "2":
                    displayAllCities();
                    break;
                case "3":
                    running = false;
                    System.out.println("\nThank you for using the Weather Information App. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter 1, 2, or 3.\n");
            }
        }
        sc.close();
    }

    // ---------- Displays the main menu ----------
    static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Search Weather by City");
        System.out.println("2. Display All Cities' Weather");
        System.out.println("3. Exit");
        System.out.println("---------------------------------------");
    }

    // ---------- Feature: City search ----------
    static void searchCityWeather(Scanner sc) {
        System.out.print("\nEnter city name: ");
        String inputCity = sc.nextLine().trim(); // string operation: trim removes extra spaces

        int index = findCityIndex(inputCity);

        if (index != -1) {
            displayWeatherDetails(index);
        } else {
            System.out.println("\nSorry, weather data for \"" + inputCity + "\" is not available.");
            System.out.println("Try one of these: " + getAvailableCitiesAsString());
        }
    }

    // ---------- Method: Search for a city (returns index or -1) ----------
    static int findCityIndex(String inputCity) {
        for (int i = 0; i < cities.length; i++) {
            // string operation: case-insensitive comparison
            if (cities[i].equalsIgnoreCase(inputCity)) {
                return i;
            }
        }
        return -1;
    }

    // ---------- Method: Display full weather details for one city ----------
    static void displayWeatherDetails(int index) {
        String city = cities[index];
        double temp = temperatures[index];
        int humidity = humidityLevels[index];

        System.out.println("\n--------- Weather Details ---------");
        System.out.println("City       : " + city);
        System.out.println("Temperature: " + temp + " °C");
        System.out.println("Humidity   : " + humidity + " %");
        System.out.println("Condition  : " + getTemperatureCondition(temp));
        System.out.println("Comfort    : " + getHumidityCondition(humidity));
        System.out.println("------------------------------------");
    }

    // ---------- Method: Display weather for all cities ----------
    static void displayAllCities() {
        System.out.println("\n===== Weather Report: All Cities =====");
        for (int i = 0; i < cities.length; i++) {
            System.out.printf("%-10s | Temp: %5.1f C | Humidity: %3d%% | %s%n",
                    cities[i], temperatures[i], humidityLevels[i], getTemperatureCondition(temperatures[i]));
        }
        System.out.println("=======================================");
    }

    // ---------- Method: Conditional logic for temperature description ----------
    static String getTemperatureCondition(double temp) {
        if (temp >= 35) {
            return "Very Hot";
        } else if (temp >= 28) {
            return "Hot";
        } else if (temp >= 20) {
            return "Pleasant";
        } else {
            return "Cold";
        }
    }

    // ---------- Method: Conditional logic for humidity description ----------
    static String getHumidityCondition(int humidity) {
        if (humidity >= 80) {
            return "Very Humid";
        } else if (humidity >= 60) {
            return "Humid";
        } else if (humidity >= 40) {
            return "Moderate";
        } else {
            return "Dry";
        }
    }

    // ---------- Method: Build a comma-separated string of available cities ----------
    static String getAvailableCitiesAsString() {
        String result = "";
        for (int i = 0; i < cities.length; i++) {
            result = result + cities[i];
            if (i != cities.length - 1) {
                result = result + ", ";
            }
        }
        return result;
    }
}
