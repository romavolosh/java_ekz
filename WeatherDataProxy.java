public class WeatherDataProxy implements WeatherObserver {
    private WeatherData realWeatherData;
    private float cachedTemperature;
    private float cachedHumidity;
    private float cachedPressure;
    private long lastUpdateTime;
    private static final long CACHE_EXPIRY_TIME = 5000;

    public WeatherDataProxy(WeatherData weatherData) {
        this.realWeatherData = weatherData;
        this.realWeatherData.addObserver(this);
    }

    public float getTemperature() {
        checkCacheValidity();
        return cachedTemperature;
    }

    public float getHumidity() {
        checkCacheValidity();
        return cachedHumidity;
    }

    public float getPressure() {
        checkCacheValidity();
        return cachedPressure;
    }

    private void checkCacheValidity() {
        if (System.currentTimeMillis() - lastUpdateTime > CACHE_EXPIRY_TIME) {
            System.out.println("⚠️  Кеш застарілий. Звертаюсь до джерела для оновлення...");
        }
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.cachedTemperature = temperature;
        this.cachedHumidity = humidity;
        this.cachedPressure = pressure;
        this.lastUpdateTime = System.currentTimeMillis();
        System.out.println("✅ Кеш оновлено в Proxy");
    }
}
