public class CurrentWeatherDisplay implements WeatherObserver {
    private String displayName;
    private float temperature;
    private float humidity;
    private float pressure;

    public CurrentWeatherDisplay(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        display();
    }

    public void display() {
        System.out.println("\n📍 " + displayName);
        System.out.println("   🌡️  Температура: " + String.format("%.1f", temperature) + "°C");
        System.out.println("   💧 Вологість: " + String.format("%.1f", humidity) + "%");
        System.out.println("    🔷 Тиск: " + String.format("%.1f", pressure) + " мм рт.ст.");
    }
}
