import java.util.ArrayList;
import java.util.List;

public class WeatherData {
    private List<WeatherObserver> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        this.observers = new ArrayList<>();
    }

    public void addObserver(WeatherObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("Спостерігач доданий. Всього спостерігачів: " + observers.size());
        }
    }

    public void removeObserver(WeatherObserver observer) {
        if (observers.remove(observer)) {
            System.out.println("Спостерігач видалений. Залишилось спостерігачів: " + observers.size());
        }
    }

    public void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    public void setWeatherData(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        System.out.println("\n Нові дані надійшли:");
        System.out.println("   Температура: " + temperature + "°C");
        System.out.println("   Вологість: " + humidity + "%");
        System.out.println("   Тиск: " + pressure + " мм рт.ст.");
        notifyObservers();
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }
}
