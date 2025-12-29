public class WeatherStatsDisplay implements WeatherObserver {
    private String displayName;
    private float maxTemperature = Float.NEGATIVE_INFINITY;
    private float minTemperature = Float.POSITIVE_INFINITY;
    private float avgTemperature = 0;
    private int updateCount = 0;

    public WeatherStatsDisplay(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        if (temperature > maxTemperature) {
            maxTemperature = temperature;
        }
        if (temperature < minTemperature) {
            minTemperature = temperature;
        }
        avgTemperature = (avgTemperature * updateCount + temperature) / (updateCount + 1);
        updateCount++;
        
        display();
    }

    public void display() {
        System.out.println("\n📊 " + displayName + " (Статистика)");
        System.out.println("   Max температура: " + String.format("%.1f", maxTemperature) + "°C");
        System.out.println("   Min температура: " + String.format("%.1f", minTemperature) + "°C");
        System.out.println("   Середня температура: " + String.format("%.1f", avgTemperature) + "°C");
        System.out.println("   Кількість оновлень: " + updateCount);
    }
}
